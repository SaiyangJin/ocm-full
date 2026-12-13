package com.heima.ocmcatmanagement.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 稀有猫表
 * </p>
 *
 * @author computer114514
 * @since 2026-04-13
 */
@Data
@TableName("rare_cat_admin")
public class RareCatAdmin implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 猫名字
     */
    private String name;

    private String catId;

    /**
     * 图标地址
     */
    private String imageUrl;

    /**
     * 数量
     */
    private Integer store;

    /**
     * 状态0下架1上架2审核3已删除
     */
    private Integer status;

    /**
     * 哪位管理员创建
     */
    private Integer createBy;

    /**
     * 0没被删1被删除了
     */
    private Boolean isDeleted;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;


}
