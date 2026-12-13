package com.heima.ocmcatmanagement;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.heima.ocmcatmanagement.mapper")
public class OcmCatManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(OcmCatManagementApplication.class, args);
    }

}
