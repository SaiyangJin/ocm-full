package com.heima.ocmcatmanagement.entity;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
//cP属性好像是从yml配置文件里边读取的。
@ConfigurationProperties(prefix = "ocm.jwt")
public class JwtProperties {
    private String secret;
    private Long expiration;
}
