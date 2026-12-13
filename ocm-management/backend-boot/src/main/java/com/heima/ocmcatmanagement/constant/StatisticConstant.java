package com.heima.ocmcatmanagement.constant;

import static com.heima.ocmcatmanagement.constant.CommonConstant.DAY;
import static com.heima.ocmcatmanagement.constant.CommonConstant.YEAR;

public class StatisticConstant {
    public final static Boolean DELETED=true;

    //false是0，代表没有被删除
    public final static Boolean NOT_DELETED=false;

    /**
     * 下架
    */
    public final static Integer DELIST=0;
    /**
     * 正常
     */
    public final static Integer NORMAL=1;
    /**
     * 审核
     */
    public final static Integer REVIEW=2;
    /**
     * titles
     */
    public final static String CAT_CARD_TITLE="新增可用普通CAT";
    public final static String RARE_CAT_CARD_TITLE="新增可用珍惜CAT";
    public final static String USER_CARD_TITLE="新增正常账号总数";
    public final static String TODAY_USER_CARD_TITLE="今日注册正常账号总数";
    /**
     * 子标题
     */
    public final static String CAT_CARD_SUBTITLE="可用普通CAT总数";
    public final static String RARE_CAT_CARD_SUBTITLE="可用珍惜CAT总数";
    public final static String USER_CARD_SUBTITLE="正常账号总数";
    public final static String TODAY_USER_CARD_SUBTITLE="实时数据";
    /**
     * 单位
     */
    public final static String CAT_CARD_UNIT=YEAR;
    public final static String RARE_CAT_CARD_UNIT=YEAR;
    public final static String USER_CARD_UNIT=YEAR;
    public final static String TODAY_USER_CARD_UNIT=DAY;

    /**
     * 子单位
     */
    public final static String CAT_CARD_SUBUNIT="";
    public final static String RARE_CAT_CARD_SUBUNIT="";
    public final static String USER_CARD_SUBUNIT="";
    public final static String TODAY_USER_CARD_SUBUNIT="";
    /**
     * 新增用户图表常量
     */
    public final static String NEW_USER_CHART_WEEK="week";
    public final static String NEW_USER_CHART_MONTH="month";
    /**
     * detailCard常量
     */
    public final static Long OWNER_HOMELESS_LINE=0L;
    public final static Integer SOLD_OUT_LINE=0;

    public final static String ONLIST_TEXT="上架";
    public final static String DELIST_TEXT="下架";
    public final static String TOTAL_TEXT="总量";

    public final static String HOMELESS_TEXT="无家可归";
    public final static String SOLD_OUT_TEXT="售空";








}
