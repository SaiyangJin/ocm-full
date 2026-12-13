package com.heima.ocmcatmanagement.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class StatisticDetailVO {
    private ArrayList<DetailCardVO> cat;
    private ArrayList<DetailCardVO> rareCat;
}
