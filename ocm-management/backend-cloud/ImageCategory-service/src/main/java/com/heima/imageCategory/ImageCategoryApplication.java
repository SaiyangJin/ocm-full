package com.heima.imageCategory;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
@SpringBootApplication
@EnableFeignClients(basePackages = "com.heima.api.client")
@EnableDiscoveryClient
@ComponentScan(basePackages = {"com.heima.imageCategory","com.heima.common",})
public class ImageCategoryApplication {
        public static void main(String[] args) {
            SpringApplication.run(ImageCategoryApplication.class,args);
        }
}