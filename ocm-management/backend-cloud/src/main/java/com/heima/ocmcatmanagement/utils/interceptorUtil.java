package com.heima.ocmcatmanagement.utils;

import cn.hutool.json.JSONUtil;
import com.heima.ocmcatmanagement.entity.Result;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;
@Component
public class interceptorUtil {
    /**
     * 单一职责:给response写入result的json,自动设置code
     * @param result
     * @param response
     * @return
     */
    public void resultIntoResponse(Result result, HttpServletResponse response) throws IOException {
        //JSONutil对象用于将对象转化为json
        String jsonStr = JSONUtil.toJsonStr(result);
//        1,设置code
        //1.5设置UTF-8（这里要先设置字符集，这下知道了？不然乱码）
        response.setContentType("application/json;charset=UTF-8");
        //2,写入json
        response.getWriter().write(jsonStr);
        //3,刷新缓存，强制推送到服务端。
        response.getWriter().flush();

    }

}
