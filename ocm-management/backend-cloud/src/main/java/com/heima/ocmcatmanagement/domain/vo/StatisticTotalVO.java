package com.heima.ocmcatmanagement.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;

@AllArgsConstructor
@NoArgsConstructor
//* 统计控制器::珍惜猫数量，普通猫数量，用户量，新增用户量
@Data
public class StatisticTotalVO {
    private ArrayList<CardVO> cards;
}
