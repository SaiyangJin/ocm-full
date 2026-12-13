package com.heima.role.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.heima.common.entity.Result;
import com.heima.role.entity.Role;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author computer114514
 * @since 2026-04-24
 */
public interface IRoleService extends IService<Role> {

    Result getRolePage(Integer page);

    Result addRole(Role role);

    Result changeRole(Integer id, Role role);

    Result deleteRole(Integer id);

    Result changeRoleStatus(Integer id, Integer status);
}
