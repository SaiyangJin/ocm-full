package com.heima.ocmcatmanagement.domain.vo;

import com.heima.ocmcatmanagement.entity.Image;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PageVO<V> {
    private Long count;
    private List<V> records;
}
