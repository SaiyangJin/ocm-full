package com.heima.image.domain.vo;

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
