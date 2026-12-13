package com.heima.ocmcatmanagement.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
    //配置类。
    @Bean
    public OpenAPI customOpenAPI(){
        return new OpenAPI().info(new Info().title("OCM后台管理系统").description("抓猫小游戏的接口文档").version("0.1"));
    }
}
