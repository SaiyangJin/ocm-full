package com.github.computer114514.service.Impl;

import aj.org.objectweb.asm.TypeReference;
import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.computer114514.domain.dto.SaveCatDTO;
import com.github.computer114514.domain.enity.CatAdmin;
import com.github.computer114514.domain.enity.Result;
import com.github.computer114514.domain.vo.CatAdminVO;
import com.github.computer114514.domain.vo.CatVO;
import com.github.computer114514.mapper.CatAdminMapper;
import com.github.computer114514.mapper.CatMapper;
import com.github.computer114514.domain.enity.Cat;
import com.github.computer114514.service.CatService;
import com.github.computer114514.utils.CacheClient;
import com.github.computer114514.utils.UserContext;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import static com.github.computer114514.constant.CatConstant.CACHE_CAT_KEY;
import static com.github.computer114514.constant.UserConstant.CAT_OF_USER_KEY;

@Service
public class CatServiceImpl extends ServiceImpl<CatMapper,Cat> implements CatService {
    @Autowired
    StringRedisTemplate stringRedisTemplate;
    @Autowired
    private CatMapper catMapper;
    @Autowired
    private CatAdminMapper catAdminMapper;
     @Autowired
    private CacheClient cacheClient;
    @Override
    public Result<Void> saveCat(SaveCatDTO saveCatDTO) {
        String id = saveCatDTO.getCatId();
        String name = saveCatDTO.getName();
        String url = saveCatDTO.getImageUrl();
        //url是什么？是图片链接，需要处理封装
        Long userId = (long) UserContext.getUser().getId();
//        if(userId==null){
//            return Result.error("用户未登录");
//        }
        Cat cat = new Cat(null, userId, id, name, url, null, null, null, null, null, null);
//        catMapper.InsertCat(url, id, name,userId);
        boolean saved = this.save(cat);
        if(!saved){
            return Result.error("保存失败");
        }
        String key=CAT_OF_USER_KEY+userId;
        stringRedisTemplate.opsForSet().add(key,id);
        return Result.success();
    }

    @Override
    public List<Cat> getCat() {
        return searchCatsList(getUserIdInThreadLocal());
    }

    @Override
    public Result delCat(String catId) {
        return delCat(catId,getUserIdInThreadLocal());
    }

    @Override
    public void updateCat(Cat cat) {
        updateCat(cat,getUserIdInThreadLocal());
    }

    @Override
    public Cat getCatById(String catId) {
/**
 * 穿透
 */
//        return cacheClient.queryWithPassThrough(CACHE_CAT_KEY,catId,Cat.class,this::getCatByIdWrapper,30L,
//                TimeUnit.MINUTES);

      return cacheClient.queryWithLogicalExpire(CACHE_CAT_KEY,catId,
              Cat.class,this::getCatByIdWrapper,30L,
              TimeUnit.MINUTES);


//        return getCatById(catId,getUserIdInThreadLocal());

    }
@Override
    public List<Cat> searchCatsList(Long userId) {
        // 1. 创建 Wrapper (Lambda 写法最安全，不会写错字段名)
        LambdaQueryWrapper<Cat> wrapper = new LambdaQueryWrapper<>();

        // 2. 构造条件: cat 表中的 userId 字段 等于 传入的 userId
        // Cat::getUserId 会自动识别为数据库的 user_id 列
        wrapper.eq(Cat::getUserId, userId);

        // 3. 执行查询 (BaseMapper 自带的方法)
        return this.baseMapper.selectList(wrapper);
    }
    @Override
    public Result delCat(String  catId, Long userId) {
        // 1. 创建 Wrapper (Lambda 写法最安全，不会写错字段名)
        LambdaQueryWrapper<Cat> wrapper = new LambdaQueryWrapper<>();

        wrapper.eq(Cat::getUserId, userId).eq(Cat::getCatId,catId);

        // 3. 执行查询 (BaseMapper 自带的方法)
        boolean remove = this.remove(wrapper);
        if(!remove){
            return Result.error("删除失败");
        }
        String key=CAT_OF_USER_KEY+userId;
        stringRedisTemplate.opsForSet().remove(key,userId);
        return Result.success();


    }
    @Override
    public void updateCat(Cat cat, Long userId) {
        LambdaUpdateWrapper<Cat> wrapper = new LambdaUpdateWrapper<>();

        // 条件
        wrapper.eq(Cat::getCatId, cat.getCatId())
                .eq(Cat::getUserId, userId);

        // 普通赋值
        wrapper.set(Cat::getName, cat.getName());

        // 自增赋值 (使用 MP 的 SFunction 和 值)
        // 语法：wrapper.set(实体类::字段, "字段名 + 值") -> 这种不行
        // 正确的高级写法是利用 SqlInjector，但对于新手，推荐直接用 setSql 并格式化
        // 为了防止 SQL 注入，最好用占位符，但 setSql 对占位符支持有限。
        // 既然 favorability 是整数，直接拼接是安全的。

        wrapper.setSql("favorability = favorability + " + (cat.getFavorability() != null ? cat.getFavorability() : 0));
        wrapper.setSql("pet_count = pet_count + " + (cat.getPetCount() != null ? cat.getPetCount() : 0));
        wrapper.setSql("walk_count = walk_count + " + (cat.getWalkCount() != null ? cat.getWalkCount() : 0));

        this.baseMapper.update(null, wrapper);
    }
    @Override
    public Cat getCatByIdWrapper(String  catId) {

        int userId = UserContext.getUser().getId();
        // 1. 创建 Wrapper (Lambda 写法最安全，不会写错字段名)
        LambdaQueryWrapper<Cat> wrapper = new LambdaQueryWrapper<>();
        // 2. 构造条件: cat 表中的 userId 字段 等于 传入的 userId
        // Cat::getUserId 会自动识别为数据库的 user_id 列
        wrapper.eq(Cat::getUserId, userId).eq(Cat::getCatId,catId);
        // 3. 执行查询 (BaseMapper 自带的方法)
        return this.baseMapper.selectOne(wrapper);
    }
    //查询用户仓库里的猫
    @Override
    public Result<List<CatVO>> queryCatByUserId(Integer userId) {
        List<Cat> rawCatList = lambdaQuery().eq(Cat::getUserId, userId).list();
        List<CatVO> catVOList = rawCatList.stream().map(rawCat -> BeanUtil.copyProperties(rawCat, CatVO.class)).toList();
        return Result.success(catVOList);
    }

    /**
     * 找共同猫
     * @param targetId
     * @return
     */
    @Override
    public Result<List<CatVO>> queryInterCat(Integer targetId) {
        int id = UserContext.getUser().getId();
        //获取两个key的交集。
        String key1=CAT_OF_USER_KEY+id;
        String key2=CAT_OF_USER_KEY+targetId;
        Set<String> interCatIdsStr = stringRedisTemplate.opsForSet().intersect(key1, key2);
        if(interCatIdsStr==null||interCatIdsStr.isEmpty()){
            return Result.success(null);
        }//得到猫id（str）
        //搜索cats

        List<Cat> cats = lambdaQuery().in(Cat::getCatId,interCatIdsStr).eq(Cat::getUserId,targetId).list();
        //封装为VO返回
        return Result.success(cats.stream().map(cat -> BeanUtil.copyProperties(cat, CatVO.class)).toList());
    }

//    @Override
//    public Result<CatAdminVO> getRandomCat(HttpServletRequest httpServletRequest) {
//        //1用于向另一个微服务发送请求(最简单的，单体项目的)
//        RestTemplate restTemplate = new RestTemplate();
//        //2restTemplate发送get请求获取CatAdminVO猫。
//        //2.5设置请求url
//        String url = "http://localhost:8081/catAdmin/getRandomCat";
//        //2.7泛型擦除问题
//
//        //2.7.1定义typeReference对象。手动确定泛型。
//        ParameterizedTypeReference<Result<CatAdminVO>> parameterizedTypeReference = new ParameterizedTypeReference<>() {
//        };
//        //2.6发送exchange请求。
//        ResponseEntity<Result<CatAdminVO>> exchange = restTemplate.exchange(url, HttpMethod.GET, null, parameterizedTypeReference);
//
//        Result<CatAdminVO> catAdminVOResult = exchange.getBody();
//        if(catAdminVOResult==null){
//            return Result.error("请求错误");
//        }
//
//
//        //尝试手动赋值
//        return Result.success(catAdminVOResult.getData());
//    }
@Override
public Result<CatAdminVO> getRandomCat() {
//0，查出cat个数。依据这个取中间一位。
    Long count = catAdminMapper.selectCount(new LambdaQueryWrapper<CatAdmin>().ne(CatAdmin::getIsDeleted, true));
    if(count==null){
        return Result.success(new CatAdminVO());
    }
    //1,随机生成一位数字0-99.
    long offset=(long)(Math.random()*count);
    //2,拼贴limit num 1；偏移num取1位。
    LambdaQueryWrapper<CatAdmin> last = new LambdaQueryWrapper<CatAdmin>().last("limit " + offset + ",1");
    CatAdmin catAdmin = catAdminMapper.selectOne(last);
    //3,不敏感的VO
    CatAdminVO catAdminVO = BeanUtil.copyProperties(catAdmin, CatAdminVO.class);
    return Result.success(catAdminVO);
}

    public Long getUserIdInThreadLocal(){
        return (long) UserContext.getUser().getId();
    }


}
