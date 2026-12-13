package com.github.computer114514.domain.dto;

import lombok.Data;

/**
 * 查询用户列表前端传入的参数
 */
@Data
public class QueryUserDTO {
    private String username;
    private Integer pageNum;
    private Integer pageSize;
}
