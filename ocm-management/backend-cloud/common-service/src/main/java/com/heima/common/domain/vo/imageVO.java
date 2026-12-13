package com.heima.common.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class imageVO {
    private Integer id;

    private String name;

    private String url;

    private Integer classId;
}
