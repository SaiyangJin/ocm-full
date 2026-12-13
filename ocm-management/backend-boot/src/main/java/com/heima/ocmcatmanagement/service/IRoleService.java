package com.heima.ocmcatmanagement.service;

import com.heima.ocmcatmanagement.entity.Result;
import com.heima.ocmcatmanagement.entity.Role;
import com.baomidou.mybatisplus.extension.service.IService;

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
