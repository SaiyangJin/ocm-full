package com.heima.ocmcatmanagement.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 
 * </p>
 *
 * @author computer114514
 * @since 2026-04-23
 */
@Getter
@Setter
@ToString
public class Notice implements Serializable {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    private String title;

    private String content;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
    @TableLogic
    //我忘记加了也成功了，自动的？？
    private Boolean isDeleted;


}
