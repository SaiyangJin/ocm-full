package com.heima.common.domain.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AdminQueryParamDTO {
    private Integer limit;
    private String  keyWord;
}
