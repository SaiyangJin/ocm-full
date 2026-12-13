package com.heima.ocmcatmanagement.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor
@Data
@NoArgsConstructor
@TableName("cat_admin")
public class CatAdmin {
    @TableId(value="id",type= IdType.AUTO)
    private Long id;

    private String catId;

    private String name;

    private String ownerNumber;

    private String imageUrl;

    private Boolean isDeleted;

    private Integer status;

    private Long createBy;


    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}
