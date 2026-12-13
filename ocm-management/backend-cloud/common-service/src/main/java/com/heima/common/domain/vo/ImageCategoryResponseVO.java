package com.heima.common.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ImageCategoryResponseVO {
    private List<ImageCategoryVO> imageCategories;

    private Integer total;
}
