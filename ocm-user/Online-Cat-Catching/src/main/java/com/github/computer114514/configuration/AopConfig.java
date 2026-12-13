package com.github.computer114514.configuration;

import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration
public class AopConfig {

    @Bean
    public org.springframework.aop.aspectj.annotation.AnnotationAwareAspectJAutoProxyCreator annotationAwareAspectJAutoProxyCreator() {
        org.springframework.aop.aspectj.annotation.AnnotationAwareAspectJAutoProxyCreator creator =
                new org.springframework.aop.aspectj.annotation.AnnotationAwareAspectJAutoProxyCreator();
        creator.setExposeProxy(true);
        return creator;
    }
}
