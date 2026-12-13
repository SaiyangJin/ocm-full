package com.heima.ocmcatmanagement.domain.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ImageCategoryVO {
    private Integer id;
    /**
     * 名称
     */
    private String name;

    /**
     * 图片数量
     */
    private Integer imageCount;

    /**
     * 第几位排名
     */
    private Double categoryOrder;

}
