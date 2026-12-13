package com.heima.common.domain.vo;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
public class AdminPageDTO {
    private Long count;
    private List<AdminVO> records;
    private List<RoleVO> roles;

}
