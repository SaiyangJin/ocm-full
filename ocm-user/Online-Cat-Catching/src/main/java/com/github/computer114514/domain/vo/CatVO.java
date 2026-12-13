package com.github.computer114514.domain.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.util.Date;
@Data

public class CatVO {
    private Long id;

    private Long userId;

    private String catId;

    private String name;

    private String imageUrl;

    private Integer age;
}
