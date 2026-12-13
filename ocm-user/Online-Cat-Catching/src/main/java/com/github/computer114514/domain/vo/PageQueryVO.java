package com.github.computer114514.domain.vo;

import com.github.computer114514.domain.enity.User;
import lombok.Data;

import java.util.List;

/**
 * 分页查询返回通用
 */
@Data
public class PageQueryVO <T> {
    private Long total;
    private List<T> data;
}
