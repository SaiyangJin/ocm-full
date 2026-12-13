package com.heima.ocmcatmanagement.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 
 * </p>
 *
 * @author computer114514
 * @since 2026-04-19
 */
@Data
@TableName("image_category")
public class ImageCategory implements Serializable {

    /**
     * 分类id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 名称
     */
    private String name;

    /**
     * 图片数量
     */
    private Integer imageCount;

    /**
     * 第几位排名
     */
    private Double categoryOrder;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    @TableLogic
    private boolean isDeleted;

}
