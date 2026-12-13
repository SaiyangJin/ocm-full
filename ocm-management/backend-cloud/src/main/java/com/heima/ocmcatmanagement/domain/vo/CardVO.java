package com.heima.ocmcatmanagement.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@AllArgsConstructor
@Data
@NoArgsConstructor
public class CardVO {
    private String title;
    private Long number;
    private String unit;
    private String subTitle;
    private Long subNumber;
    private String subUnit;
}
