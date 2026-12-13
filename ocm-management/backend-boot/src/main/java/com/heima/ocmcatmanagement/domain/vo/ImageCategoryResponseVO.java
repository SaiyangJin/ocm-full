package com.heima.ocmcatmanagement.domain.vo;

import com.heima.ocmcatmanagement.entity.ImageCategory;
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
