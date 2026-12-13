package com.github.computer114514.domain.dto;

import lombok.Data;

/**
 * 保存cat的dto
 */
@Data
public class SaveCatDTO {
    private  String name;
    private  String imageUrl;
    private  String catId;
}
