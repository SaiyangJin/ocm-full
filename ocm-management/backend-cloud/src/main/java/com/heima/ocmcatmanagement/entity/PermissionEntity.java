package com.heima.ocmcatmanagement.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("permission")
public class PermissionEntity {
    @TableId(value = "rule_name")
    //value指定字段名(当字段与数据库表不符的时候)，type:NONE,INPUT一样，ASSIGN_ID雪花
    private String ruleName;
    private String description;
    private String apiPath;
    private String httpMethod;
    private Boolean isActive;
    private Integer permissionLevel;
//    private Integer menuId;
}
