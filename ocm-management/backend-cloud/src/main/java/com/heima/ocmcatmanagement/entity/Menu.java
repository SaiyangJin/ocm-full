package com.heima.ocmcatmanagement.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

//Menu类而已。
@Data
@TableName("menu")
@AllArgsConstructor
@NoArgsConstructor
public class Menu {
    @TableId(value="id",type= IdType.AUTO)
    private Integer id;
    private String icon;
    //地址名
    private String frontPath;
    //访问等级
    private Integer permissionLevel;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    //菜单当前状态
    private Integer status;
    private String description;
    //父菜单等级
    private Integer parentId;
    private String menuName;
}
