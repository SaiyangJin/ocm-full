package com.heima.ocmcatmanagement.domain.dto;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class AddAdminDTO {
    private Long id;

    private String username;

    private String password;

    private String avatar;

    private Integer status;

    private Integer roleCode;
    //安保等级。
    private Integer role;


}
