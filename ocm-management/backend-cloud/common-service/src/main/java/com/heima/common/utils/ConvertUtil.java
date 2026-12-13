package com.heima.common.utils;

import cn.hutool.json.JSONUtil;
import com.heima.common.domain.dto.AdminDTO;
import com.heima.common.entity.Admin;
import com.heima.common.entity.Result;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;

@Component
public class ConvertUtil {
    //当data数据层面就是这个clazz的时候，转化为json然后转换为你要的clazz
    public <T> T ObjectJSONToClass(Object data,Class<T> clazz){
        if(data==null){
            return null;
        }
        String jsonStr = JSONUtil.toJsonStr(data);
        return  JSONUtil.toBean(jsonStr, clazz);
    }
    public <T> List<T> ObjectJSONToList(Object data, Class<T> clazz){
        if(data==null){
            return null;
        }
        String jsonStr = JSONUtil.toJsonStr(data);
        return  JSONUtil.toList(jsonStr, clazz);
    }
}
