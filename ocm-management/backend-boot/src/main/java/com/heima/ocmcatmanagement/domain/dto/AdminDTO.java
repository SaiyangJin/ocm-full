package com.heima.ocmcatmanagement.domain.dto;

import com.heima.ocmcatmanagement.domain.vo.RoleVO;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@Setter
public class AdminDTO {
    //特俗的。。。。。。。。。。。
    //id和name混合在一起了
    private String codeName;
    private Integer roleId;
    private Integer roleLevel;



    private Long id;

    private String username;

    private String password;

    private String avatar;

    private Integer status;

    private LocalDateTime lastLoginIn;

    private Integer role;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}
