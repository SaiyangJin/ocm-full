package com.heima.admin.domain.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AdminQueryParamDTO {
    private Integer limit;
    private String  keyWord;
}
