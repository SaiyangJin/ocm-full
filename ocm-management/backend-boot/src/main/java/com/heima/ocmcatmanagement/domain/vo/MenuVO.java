package com.heima.ocmcatmanagement.domain.vo;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class MenuVO {
    private Integer id;
    private String menuName;
    //菜单名
    private String icon;
    //地址名
    private String frontPath;
    private Integer permissionLevel;
    //菜单当前状态
    private Integer status;
    //子菜单
    private List<MenuVO> child;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private Integer parentId;
    private String description;
}
