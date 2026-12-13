package com.heima.ocmcatmanagement.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import lombok.Getter;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 管理员表
 * </p>
 *
 * @author computer114514
 * @since 2026-04-01
 */
@Data
public class Admin implements Serializable {

    @Getter
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private Integer roleCode;

    private String username;

    private String password;

    private String avatar;

    private Integer status;

    private LocalDateTime lastLoginIn;

    private Integer role;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;


    @Override
    public String toString() {
        return "Admin{" +
            "id = " + id +
            ", username = " + username +
            ", password = " + password +
            ", avatar = " + avatar +
            ", status = " + status +
            ", lastLoginIn = " + lastLoginIn +
            ", role = " + role +
            ", createTime = " + createTime +
            ", updateTime = " + updateTime +
        "}";
    }
}
