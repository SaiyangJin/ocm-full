package com.heima.common.config;


import com.heima.common.interceptor.AdminInfoInterceptor;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.DispatcherServlet;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@ConditionalOnClass(DispatcherServlet.class)
public class WebMvcConfig implements WebMvcConfigurer {


    private final AdminInfoInterceptor adminInfoInterceptor;

    public WebMvcConfig(AdminInfoInterceptor adminInfoInterceptor){
        this.adminInfoInterceptor = adminInfoInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(adminInfoInterceptor).addPathPatterns("/**").excludePathPatterns(
                "/admin/login",
                "/catAdmin/getRandomCat",
                "/doc.html/**",
                "/v3/api-docs/**",
                "/swagger-ui.html"
                ).order(2);
    }
}
