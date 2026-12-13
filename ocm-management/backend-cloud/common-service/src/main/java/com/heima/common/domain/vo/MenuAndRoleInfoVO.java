package com.heima.common.domain.vo;

import lombok.Data;

import java.util.List;

@Data
public class MenuAndRoleInfoVO {
    //菜单们
    private List<MenuVO> menus;
    //权限功能
    private List<String> ruleNames;
}
