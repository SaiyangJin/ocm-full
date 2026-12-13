package com.heima.ocmcatmanagement.domain.vo;

import com.heima.ocmcatmanagement.domain.dto.AdminDTO;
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
