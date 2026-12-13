package com.github.computer114514.domain.enity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("rare_cat_order")
public class RareCatOrder {
    private Integer userId;
    @TableId(value = "cat_id")
    private String catId;
    private Long orderId;
}
