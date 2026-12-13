package com.heima.admin.domain.vo;

import com.heima.common.domain.vo.RoleVO;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AdminVO {
    private RoleVO roleVO;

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
