package com.heima.ocmcatmanagement.controller;

import com.heima.ocmcatmanagement.annotate.RequirePermission;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.heima.ocmcatmanagement.domain.vo.*;
import com.heima.ocmcatmanagement.entity.CatAdmin;
import com.heima.ocmcatmanagement.entity.RareCatAdmin;
import com.heima.ocmcatmanagement.entity.Result;
import com.heima.ocmcatmanagement.entity.User;
import com.heima.ocmcatmanagement.mapper.CatAdminMapper;
import com.heima.ocmcatmanagement.mapper.RareCatAdminMapper;
import com.heima.ocmcatmanagement.mapper.UserMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static com.heima.ocmcatmanagement.constant.StatisticConstant.*;

/**
 * 统计控制器::珍惜猫数量，普通猫数量，用户量，新增用户量
 */
@RestController
@RequestMapping("/statistic")
@Slf4j
@Tag(name="统计接口",description = "三个部分,total,CatStatus,RareCatStatus")
public class StatisticController {
    @Resource
    private CatAdminMapper catAdminMapper;
    @Resource
    private RareCatAdminMapper rareCatAdminMapper;
    @Resource
    private UserMapper userMapper;

    /**
     * 获取四个卡片数据。
     * title;
     * number;
     * unit;
     * subTitle;
     * subNumber;
     * subUnit
     * @return
     */
    @GetMapping("/total")
    @Operation(summary = "卡片Total接口")
    @Transactional

    @RequirePermission(ruleName = "statisticTotal",desc="统计总览",level = 1)

    public Result getTotalStatistic(){
        //0，获取一年前，到现在。
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime oneYearToNow = now.minusYears(1);

        //01,普通猫

        //01.1今年猫数
        //TODO 可以衍生出用户上传猫，加入民间猫池，供大家捕获。像咸鱼那样，有官方(后台管理系统添加)，还有民间上传(用户自己上传)，统计猫的数量就是在统计这些加起来猫的数量，上传官方审核，后台管理系统事情就多了，挺有意思。
        LambdaQueryWrapper<CatAdmin> catCountYearWrapper = new LambdaQueryWrapper<CatAdmin>()
                .eq(CatAdmin::getIsDeleted, NOT_DELETED)
                .eq(CatAdmin::getStatus, NORMAL)
                .lt(CatAdmin::getCreateTime,now)
                .ge(CatAdmin::getCreateTime,oneYearToNow);
        Long catYearCount = catAdminMapper.selectCount(catCountYearWrapper);
        //01.2总计猫数
        LambdaQueryWrapper<CatAdmin> catCountWrapper = new LambdaQueryWrapper<CatAdmin>().eq(CatAdmin::getIsDeleted, NOT_DELETED).eq(CatAdmin::getStatus, NORMAL);
        Long catCount = catAdminMapper.selectCount(catCountWrapper);
        CardVO catCardVO = new CardVO(CAT_CARD_TITLE, catYearCount, CAT_CARD_UNIT, CAT_CARD_SUBTITLE, catCount, CAT_CARD_SUBUNIT);


        //02,珍惜猫总量，一年新增珍惜猫，总计珍惜猫。
        LambdaQueryWrapper<RareCatAdmin> rareCatCountWrapper = new LambdaQueryWrapper<RareCatAdmin>().eq(RareCatAdmin::getIsDeleted, NOT_DELETED).eq(RareCatAdmin::getStatus, NORMAL);
        Long rareCatCount = rareCatAdminMapper.selectCount(rareCatCountWrapper);
        LambdaQueryWrapper<RareCatAdmin> rareCatYearCountWrapper = new LambdaQueryWrapper<RareCatAdmin>()
                .eq(RareCatAdmin::getIsDeleted, NOT_DELETED)
                .eq(RareCatAdmin::getStatus, NORMAL)
                .lt(RareCatAdmin::getCreateTime,now)
                .ge(RareCatAdmin::getCreateTime,oneYearToNow);
        Long rareCatYearCount = rareCatAdminMapper.selectCount(rareCatYearCountWrapper);
        CardVO rareCatCardVO = new CardVO(RARE_CAT_CARD_TITLE,rareCatYearCount , RARE_CAT_CARD_UNIT, RARE_CAT_CARD_SUBTITLE, rareCatCount, RARE_CAT_CARD_SUBUNIT);

        //03,用户总量，一年新增账号总数，正常账号总数。
        LambdaQueryWrapper<User> userCountWrapper = new LambdaQueryWrapper<User>()
                .eq(User::getStatus, NORMAL)
                .eq(User::getIsDeleted, NOT_DELETED);
        Long userCount = userMapper.selectCount(userCountWrapper);
        LambdaQueryWrapper<User> userYearCountWrapper = new LambdaQueryWrapper<User>()
                .eq(User::getStatus, NORMAL)
                .eq(User::getIsDeleted, NOT_DELETED)
                .lt(User::getCreateTime,now)
                .ge(User::getCreateTime,oneYearToNow);
        Long userYearCount = userMapper.selectCount(userYearCountWrapper);
        CardVO userCardVO = new CardVO(USER_CARD_TITLE, userYearCount, USER_CARD_UNIT, USER_CARD_SUBTITLE, userCount, USER_CARD_SUBUNIT);

        //04,今日新增用户总量
        LocalDate localDate = now.toLocalDate();
        LocalDateTime clock0 = localDate.atStartOfDay();
        LocalDateTime clock24 = localDate.plusDays(1).atStartOfDay();
        LambdaQueryWrapper<User> todayUserCountWrapper = new LambdaQueryWrapper<User>()
                .eq(User::getStatus, NORMAL)
                .eq(User::getIsDeleted, NOT_DELETED)
                .lt(User::getCreateTime,clock24)
                .ge(User::getCreateTime,clock0);
        Long todayUserCount = userMapper.selectCount(todayUserCountWrapper);
        CardVO todayUserCardVO = new CardVO(TODAY_USER_CARD_TITLE, todayUserCount, TODAY_USER_CARD_UNIT, TODAY_USER_CARD_SUBTITLE, null, TODAY_USER_CARD_SUBUNIT);
        //05，封装返回
        ArrayList<CardVO> cardVOS =new ArrayList<>();
        cardVOS.add(catCardVO);
        cardVOS.add(rareCatCardVO);
        cardVOS.add(userCardVO);
        cardVOS.add(todayUserCardVO);

        StatisticTotalVO statisticTotalVO = new StatisticTotalVO();
        statisticTotalVO.setCards(cardVOS);
        return Result.success(statisticTotalVO);

    }

    /**
     * 这不就全参构造吗？
     */

    /**
     * 新增用户图表接口
     * @return
     */
    @GetMapping("/chart")
    @Operation(summary = "图标xy接口")
    @Transactional
    @RequirePermission(ruleName = "statisticChart",desc="统计图表",level = 1)
    public Result getChartStatistic(@RequestParam String type){
        //1. 先获得基本的现在时间。还有新的x轴集合，还有y轴集合。
        LocalDateTime now = LocalDateTime.now();
        ArrayList<String> x = new ArrayList<>();
        ArrayList<String> y = new ArrayList<>();
        //2. 转换为localdate。
        LocalDate localDate = now.toLocalDate();
        //3,定义终止时。
        LocalDateTime clockBefore=now;
        LocalDateTime clockAfter=now;
        if(Objects.equals(type, NEW_USER_CHART_WEEK)){
            clockBefore=localDate.minusDays(6).atStartOfDay();
            clockAfter=localDate.plusDays(1).atStartOfDay();
        }else if(Objects.equals(type,NEW_USER_CHART_MONTH)){
            clockBefore=localDate.minusDays(29).atStartOfDay();
            clockAfter=localDate.plusDays(1).atStartOfDay();
        }
        //4，构造条件
        QueryWrapper<User> queryWrapper = new QueryWrapper<User>()
                .select("DATE_FORMAT(create_time,'%Y-%m-%d') as day", "COUNT(*) as count")
                .lt("create_time", clockAfter)
                .ge("create_time", clockBefore)
                .groupBy("DATE_FORMAT(create_time,'%Y-%m-%d')")
                .orderByDesc("DATE_FORMAT(create_time,'%Y-%m-%d')");
        //5,真正的查询
        List<Map<String, Object>> list = userMapper.selectMaps(queryWrapper);
        log.info(list.toString());
        //6,解构到x,y中
        list.forEach(map->{
            //获得第一个key就是日期。
//            String key1 = CollUtil.getFirst(map.keySet());
//            String val1 = CollUtil.getFirst(map.values()).toString();
            String day = map.get("day").toString();
            String count = map.get("count").toString();
            x.add(day);
            y.add(count);
        });
        //7,封装返回
        StatisticXYVO statisticXyvo = new StatisticXYVO();
        statisticXyvo.setX(x);
        statisticXyvo.setY(y);

        return Result.success(statisticXyvo);

    }
    /**
     得到细节卡片
     *
     */
    @GetMapping("/detail")
    @Operation(summary = "细节卡片接口")
    @Transactional
    @RequirePermission(ruleName = "statisticDetail",desc="统计卡片",level = 1)
    public Result getDetailStatistic(){
        //0，detailVO类中的两个数组定义
        ArrayList<DetailCardVO> catDetails = new ArrayList<>();
        ArrayList<DetailCardVO> rareCatDetails = new ArrayList<>();
        //1,定义detailCard类，定义VO结果类
        //2,猫:，，，
        //1,查询总量,(删了就是状态是0，isdeleted是,但是审核的不算在内)
        LambdaQueryWrapper<CatAdmin> notDeletedWrapper = new LambdaQueryWrapper<CatAdmin>()
                .eq(CatAdmin::getIsDeleted, NOT_DELETED).ne(CatAdmin::getStatus, REVIEW);
        Long catTotal = catAdminMapper.selectCount(notDeletedWrapper);
        catDetails.add(new DetailCardVO(TOTAL_TEXT,catTotal));
        //2,上架(正常，没被删的)
        LambdaQueryWrapper<CatAdmin>  onListWrapper= new LambdaQueryWrapper<CatAdmin>()
                .eq(CatAdmin::getIsDeleted, NOT_DELETED).ne(CatAdmin::getStatus, REVIEW).eq(CatAdmin::getStatus, NORMAL);
        Long onListCatNumber = catAdminMapper.selectCount(onListWrapper);
        catDetails.add(new DetailCardVO(ONLIST_TEXT,onListCatNumber));
        //3,无家可归（正常）
        LambdaQueryWrapper<CatAdmin> homelessWrapper = new LambdaQueryWrapper<CatAdmin>()
                .eq(CatAdmin::getIsDeleted, NOT_DELETED).ne(CatAdmin::getStatus, REVIEW).le(CatAdmin::getOwnerNumber, OWNER_HOMELESS_LINE).eq(CatAdmin::getStatus, NORMAL);
        Long homelessNumber = catAdminMapper.selectCount(homelessWrapper);
        catDetails.add(new DetailCardVO(HOMELESS_TEXT,homelessNumber));
        //4,下架
        LambdaQueryWrapper<CatAdmin>  deListWrapper= new LambdaQueryWrapper<CatAdmin>()
                .eq(CatAdmin::getIsDeleted, NOT_DELETED).ne(CatAdmin::getStatus, REVIEW).eq(CatAdmin::getStatus, DELIST);
        Long deListCatNumber = catAdminMapper.selectCount(deListWrapper);
        catDetails.add(new DetailCardVO(DELIST_TEXT,deListCatNumber));

        //3,珍惜猫：1，总量，上架，卖光，下架。

        LambdaQueryWrapper<RareCatAdmin> notDeletedRareCatWrapper = new LambdaQueryWrapper<RareCatAdmin>()
                .eq(RareCatAdmin::getIsDeleted, NOT_DELETED).ne(RareCatAdmin::getStatus, REVIEW);
        Long rareCatTotal = rareCatAdminMapper.selectCount(notDeletedRareCatWrapper);
        rareCatDetails.add(new DetailCardVO(TOTAL_TEXT,rareCatTotal));

        //2,上架(正常，没被删的)
        LambdaQueryWrapper<RareCatAdmin>  rareOnListWrapper= new LambdaQueryWrapper<RareCatAdmin>()
                .eq(RareCatAdmin::getIsDeleted, NOT_DELETED).ne(RareCatAdmin::getStatus, REVIEW).eq(RareCatAdmin::getStatus, NORMAL);
        Long rareOnListCatNumber = rareCatAdminMapper.selectCount(rareOnListWrapper);
        rareCatDetails.add(new DetailCardVO(ONLIST_TEXT,rareOnListCatNumber));

        //3,卖光的
        LambdaQueryWrapper<RareCatAdmin> rareHomelessWrapper = new LambdaQueryWrapper<RareCatAdmin>()
                .eq(RareCatAdmin::getIsDeleted, NOT_DELETED).ne(RareCatAdmin::getStatus, REVIEW).le(RareCatAdmin::getStore, SOLD_OUT_LINE).eq(RareCatAdmin::getStatus, NORMAL);
        Long rareSoldOutNumber = rareCatAdminMapper.selectCount(rareHomelessWrapper);
        rareCatDetails.add(new DetailCardVO(SOLD_OUT_TEXT,rareSoldOutNumber));

        //4,下架
        LambdaQueryWrapper<RareCatAdmin>  rareDeListWrapper= new LambdaQueryWrapper<RareCatAdmin>()
                .eq(RareCatAdmin::getIsDeleted, NOT_DELETED).ne(RareCatAdmin::getStatus, REVIEW).eq(RareCatAdmin::getStatus, DELIST);
        Long rareDeListCatNumber = rareCatAdminMapper.selectCount(rareDeListWrapper);
        rareCatDetails.add(new DetailCardVO(DELIST_TEXT,rareDeListCatNumber));

        //4,封装返回
        //4.1封装到了deatilcard类。
        StatisticDetailVO statisticDetailVO = new StatisticDetailVO(catDetails, rareCatDetails);
        return Result.success(statisticDetailVO);
    }



//    private static CardVO getCardVO(String title,Long number,String unit,String subTitle,Long subNumber,String subUnit) {
//        CardVO cardVO = new CardVO();
//        cardVO.setTitle(title);
//        cardVO.setNumber(number);
//        cardVO.setUnit(unit);
//        cardVO.setSubTitle(subTitle);
//        cardVO.setSubNumber(subNumber);
//        cardVO.setSubUnit(subUnit);
//        return cardVO;
//    }
}
