package com.github.computer114514.configuration;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import com.github.computer114514.domain.enity.Result;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MyBatisPlusConfig {
    //配置拦截器。
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        //1,mp拦截器对象
        MybatisPlusInterceptor mybatisPlusInterceptor = new MybatisPlusInterceptor();
        //2,拦截器内部加入分页拦截器指定数据库。
        mybatisPlusInterceptor.addInnerInterceptor(new PaginationInnerInterceptor(DbType.MYSQL));
        //3,返回mp拦截器
        return mybatisPlusInterceptor;
    }

}
