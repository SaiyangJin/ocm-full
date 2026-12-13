package com.heima.ocmcatmanagement.domain.vo;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class InfoVO {
    //菜单们
    private List<MenuVO> menus;
    //权限功能
    private List<String> ruleNames;
}
