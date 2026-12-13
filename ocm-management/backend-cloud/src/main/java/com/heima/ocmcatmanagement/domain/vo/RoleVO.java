package com.heima.ocmcatmanagement.domain.vo;

import lombok.Getter;
import lombok.Setter;
import org.apache.ibatis.annotations.Select;

@Getter
@Setter
public class RoleVO {
    private String name;
    private Integer id;
    private Integer level;
}
