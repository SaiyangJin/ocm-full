package com.heima.common.utils;

public class MenuToPermissionUtil {
    public String FrontPathToRuleName(String frontPath){
        if(frontPath==null||frontPath.isEmpty()){
            return "";
        }
        String[] split = frontPath.split("/");
        return split[split.length - 1];
    }
}
