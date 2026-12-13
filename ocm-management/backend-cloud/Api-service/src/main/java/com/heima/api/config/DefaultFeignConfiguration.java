package com.heima.api.config;

import com.heima.common.entity.Admin;
import com.heima.common.utils.AdminHolder;
import feign.Logger;
import feign.RequestInterceptor;
import feign.RequestTemplate;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;

public class DefaultFeignConfiguration {
    @Resource
    private AdminHolder adminHolder;
    @Bean
    public Logger.Level logLevel(){
        return Logger.Level.FULL;
    }
    @Bean
    //配置，feign拦截器，每次feign请求的时候就携带userholder的admin数据
    public RequestInterceptor FeignInterceptor(){
        return new RequestInterceptor(){
            @Override
            public void apply(RequestTemplate requestTemplate) {
                Integer adminId = adminHolder.getAdminId();
                if(adminId==null){
                    return ;
                }
                requestTemplate.header("admin-id",String.valueOf(adminId));
            }
        };
    }
}
