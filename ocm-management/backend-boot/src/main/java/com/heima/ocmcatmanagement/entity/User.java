package com.heima.ocmcatmanagement.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@TableName("user")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
    @TableId(value="id",type = IdType.AUTO)
    private Integer id;
    private String username;
    private String password;
    private LocalDateTime lastLoginIn;
    private String phone;
    private String imageUrl;
    private Boolean isDeleted;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

}
