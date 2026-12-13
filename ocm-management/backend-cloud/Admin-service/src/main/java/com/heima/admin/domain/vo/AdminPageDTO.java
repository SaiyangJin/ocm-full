package com.heima.admin.domain.vo;

import com.heima.common.domain.vo.RoleVO;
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
