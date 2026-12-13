package com.github.computer114514.service.Impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.computer114514.domain.enity.RareCatOrder;
import com.github.computer114514.domain.enity.BuyRareLog;
import com.github.computer114514.domain.enity.Cat;
import com.github.computer114514.domain.enity.RareCat;
import com.github.computer114514.domain.enity.Result;
import com.github.computer114514.domain.vo.RareCatVO;
import com.github.computer114514.domain.vo.SecKillVO;
import com.github.computer114514.mapper.RareCatMapper;
import com.github.computer114514.service.BuyRareLogService;
import com.github.computer114514.service.CatService;
import com.github.computer114514.service.RareCatOrderService;
import com.github.computer114514.service.RareCatService;
import com.github.computer114514.utils.RedisIdWorker;
import com.github.computer114514.utils.UserContext;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.concurrent.*;

import static com.github.computer114514.constant.CatConstant.RARE_CAT_STOCK;

@Service
@Slf4j
public class RareCatServiceImpl extends ServiceImpl<RareCatMapper,RareCat> implements RareCatService {
    @Resource
    private StringRedisTemplate stringRedisTemplate;
    @Autowired
    private RareCatMapper rareCatMapper;
    @Autowired
    private BuyRareLogService buyRareLogService;
    @Autowired
    private CatService catService;
    @Autowired
    private RedisIdWorker redisIdWorker;
    @Autowired
    private RedissonClient redissonClient;
    @Autowired
    private RareCatOrderService rareCatOrderService;


    private static final DefaultRedisScript<Long> RARE_CAT_SECKILL_SCRIPT;

    static{
        RARE_CAT_SECKILL_SCRIPT= new DefaultRedisScript<>();
        //定义一个script对象。
        RARE_CAT_SECKILL_SCRIPT.setLocation(new ClassPathResource("RareCatSecKill.lua"));
        //设置lua位置
        RARE_CAT_SECKILL_SCRIPT.setResultType(Long.class);
        //设置返回类型
    }

    /**
     *得到珍惜猫图片
     * @return
     */
    @Override
    public RareCatVO getRareCat() {
        RareCat currentRareCat = getCurrentRareCat();
        if(currentRareCat==null){
            return null;
        }
            return BeanUtil.copyProperties(currentRareCat, RareCatVO.class);
        //查到的数据拷贝进去,返回
    }

    /**
     * 得到珍惜猫秒杀时间。
     * @return
     */
    @Override
    public Result<SecKillVO> getSecKillTime() {
        RareCat currentRareCat = getCurrentRareCat();
        //获取三段时间
        LocalDateTime beginTime = currentRareCat.getBeginTime();
        DateTime date = DateUtil.date(beginTime);
        long BeginTimeStamp = date.getTime();
        log.debug("什锦锉",BeginTimeStamp);


        long EndTimeStamp = DateUtil.date(currentRareCat.getEndTime()).getTime();
        log.debug("什锦锉",EndTimeStamp);

        LocalDateTime now = LocalDateTime.now();
        long NowTimeStamp = DateUtil.date(now).getTime();
        log.debug("什锦锉",NowTimeStamp);

        //返回数据判断。
        SecKillVO secKillVO = new SecKillVO();

        if(NowTimeStamp<BeginTimeStamp){
            secKillVO.setRemainTime((int) ((BeginTimeStamp - NowTimeStamp) / 1000));
        }
        else if(NowTimeStamp<EndTimeStamp){
            secKillVO.setRemainTime(0);
        }else{
            secKillVO.setRemainTime(-1);
        }
        return Result.success(secKillVO);
    }

    //该死的阻塞队列
    private BlockingQueue<RareCatOrder> blockQueue=new ArrayBlockingQueue<>(1024*1024);
    //该死的线程池处理订单。
    private static final ExecutorService SECKILL_ORDER_EXECUTOR= Executors.newSingleThreadExecutor();

    /**
     * 下单,买珍惜猫
     *
     * @return
     */
    @Override
    @Transactional
    public Result<Long> buyRareCat(String rareCatId) {

        int userId = UserContext.getUser().getId();
        //执行脚本，判断库存和一人一单
        Long StockAndOneCheck = stringRedisTemplate.execute(RARE_CAT_SECKILL_SCRIPT
                , Collections.emptyList()
                , rareCatId
                , Integer.toString(userId));
        //如果不合理返回
        if(StockAndOneCheck!=0){
            return Result.error(StockAndOneCheck==1?"库存不足":"一人多单可不行哦");
        }
        //恭喜通过判断库存和一人一单检查，新建订单，
        RareCatOrder rareCatOrder = new RareCatOrder();
        long orderId = redisIdWorker.nextId("RareCatOrder");
        rareCatOrder.setOrderId(orderId);
        rareCatOrder.setCatId(rareCatId);
        rareCatOrder.setUserId(userId);
        //加入阻塞队列
        blockQueue.add(rareCatOrder);
        //定义线程porxy
        proxy=(RareCatService) AopContext.currentProxy();
        //没啦，业务结束了。
        return Result.success(orderId);
    }

    /**
     * 初始化
     */
    @PostConstruct
    public void init(){
        //线程开始工作，submit就是提交一个runnable方法，开始运行。
        SECKILL_ORDER_EXECUTOR.submit(new handleRareCatOrder());
    }
    /**
     * 不断工作的类，继承runnable接口，才可以被线程接收。
     * 相当于保存订单。
     *
     */
    public class handleRareCatOrder implements Runnable{
        @Override
        public void run() {
            while(true){
                try {
                    //大异常，订单处理失败！
                    RareCatOrder handlingRareCatOrder = blockQueue.take();
                    handleCurrRareCatOrder(handlingRareCatOrder);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    /**
     * 处理订单（保存）的方法
     */
    private RareCatService proxy;
    @Transactional
    public void handleCurrRareCatOrder(RareCatOrder handlingRareCatOrder) throws InterruptedException {
        LocalDateTime now = LocalDateTime.now();
        //检查库存。
        RareCat currentRareCat = this.getCurrentRareCat();
        //检查时间正确否。
        DateTime date = DateUtil.date(currentRareCat.getEndTime());
        long EndTimeStamp = date.getTime();

        long NowTimeStamp = DateUtil.date(now).getTime();
        if(NowTimeStamp>EndTimeStamp){
            return ;
        }

        //保存猫到当前用户的仓库。
        Integer userId = handlingRareCatOrder.getUserId();
        //这里获取锁，因为这里是事故，保证一个一个来。

        //获取对象，一个用户一把锁，防止一人多单。
        RLock lock = redissonClient.getLock("lock:seckill:user"+userId);
        boolean isLock = lock.tryLock(10, 120, TimeUnit.SECONDS);
        if(!isLock){
            //获取锁失败,说明已经被获取到了，说明有其他线程正在处理这个订单
            return ;
        }
        //线程们只能单个执行的逻辑
        try {
            proxy.createCurrRareCatOrder(handlingRareCatOrder);
        } catch (Exception e) {
           throw new InterruptedException();
        }finally {
            //总要解锁
            lock.unlock();
        }
    }

    /**
     * 真正的扣库存，保存操作日记，保存订单。
     * @param handlingRareCatOrder
     */
    @Override
    public void createCurrRareCatOrder(RareCatOrder handlingRareCatOrder) {
        //获得当前的猫
        RareCat currentRareCat = this.getCurrentRareCat();
        //尝试更新库存，失败回滚
        String catId = currentRareCat.getId();
        Integer userId = handlingRareCatOrder.getUserId();
        //观察仓库里有没有这个用户的这个猫，如果有，返回错误信息。
        //构造有无条件

//        LambdaQueryWrapper<Cat> catLambdaQueryWrapper =
//                new LambdaQueryWrapper<Cat>()
//                        .eq(Cat::getCatId,catId)
//                        .eq(Cat::getUserId,userId);
//        Cat one = catService.getOne(catLambdaQueryWrapper);
//        if(one!=null){
//            return Result.error("你已经买了");
//        }

        //将猫存入当前用户的仓库。扣减库存，同时判断getCurrentRareCat是否超时。;
//        LambdaUpdateWrapper<RareCat> BuyRareCatWrapper = new LambdaUpdateWrapper<>();
//        LambdaUpdateWrapper<RareCat> wrapper = BuyRareCatWrapper
//                .setSql("store = store-1")
//                .lt(RareCat::getBeginTime, now)
//                .gt(RareCat::getEndTime, now);
//        RareCat::getBeginTime等价于return RareCat.getBeginTime()
//        RareCat currentRareCat = getOne(wrapper);
        boolean success = update().setSql("store = store-1")
                .gt("store", 0).update();
        if(!success){
            return ;
        }

        //新建普通的珍惜猫
        Cat cat = new Cat();
        cat.setCatId(catId);
        cat.setUserId((long) userId);
        cat.setName(currentRareCat.getName());
        cat.setImageUrl(currentRareCat.getUrl());
        //把珍惜猫保存到前端用户的仓库里
        boolean save = catService.save(cat);
        if(!save){
            return ;
        }
        //记录当前用户操作日志
        BuyRareLog log = new BuyRareLog();
        log.setId(redisIdWorker.nextId("BuyRareLog"));
        log.setDes("买入id为"+catId+"的珍惜猫");
        log.setUserId(userId);
        //保存操作日志
        boolean saved = buyRareLogService.save(log);
        if(!saved){
            return ;
        }
        //保存订单。
        rareCatOrderService.save(handlingRareCatOrder);
    }

    /**
     * 创建珍惜猫
     * 传入珍惜猫的数据
     *
     * @param
     * @return
     */
    @Override
    public Result<RareCat> createRareCat(RareCat rareCat) {
        String catId = rareCat.getId();
        //rareCat表保存rareCat
        boolean saved = save(rareCat);
        if(!saved){
            return Result.error("保存珍惜猫错误");
        }
        //获取库存
        stringRedisTemplate.opsForValue().set(RARE_CAT_STOCK+catId, String.valueOf(rareCat.getStore()));
//        stringRedisTemplate.opsForSet().add(RARE_CAT_BUYER+catId,rareCat);
        return Result.success(rareCat);
    }


    /**
     * 得到现在的珍惜猫。
     * @return
     */
    private RareCat getCurrentRareCat() {
        //构造条件where begin_time<now and end_time>now
        LambdaQueryWrapper<RareCat> CorrectTimeWrapper = new LambdaQueryWrapper<>();
        LocalDateTime now = LocalDateTime.now();
//        RareCat::getBeginTime等价于return RareCat.getBeginTime()
//        CorrectTimeWrapper.lt(RareCat::getBeginTime,now);
//        CorrectTimeWrapper.gt(RareCat::getEndTime,now);
        //筛选
        return getOne(CorrectTimeWrapper);
    }

}
