package com.heima.ocmcatmanagement.config;

import com.heima.ocmcatmanagement.interceptor.RefreshTokenInterceptor;
import com.heima.ocmcatmanagement.interceptor.TokenInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConifg implements WebMvcConfigurer {

    private RefreshTokenInterceptor refreshTokenInterceptor;

    private TokenInterceptor tokenInterceptor;

    public WebMvcConifg(TokenInterceptor tokenInterceptor,RefreshTokenInterceptor refreshTokenInterceptor){
        this.tokenInterceptor=tokenInterceptor;
        this.refreshTokenInterceptor=refreshTokenInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(refreshTokenInterceptor).order(1);
        registry.addInterceptor(tokenInterceptor).addPathPatterns("/**").excludePathPatterns(
                "/admin/login",
                "/catAdmin/getRandomCat",
                "/doc.html/**",
                "/v3/api-docs/**",
                "/swagger-ui.html"
                ).order(2);
    }
}
