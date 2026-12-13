package com.heima.ocmcatmanagement.domain.vo;

import lombok.Data;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Date;

@Data
public class LoginVO {
    private  String token;
    private String username;
    private String avatar;
    private Integer status;
    private  Integer role;
    private LocalDateTime lastLoginIn;
}
