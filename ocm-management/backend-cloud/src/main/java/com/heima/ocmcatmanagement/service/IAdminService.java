package com.heima.ocmcatmanagement.service;

import com.heima.ocmcatmanagement.domain.dto.AddAdminDTO;
import com.heima.ocmcatmanagement.domain.dto.AdminQueryParamDTO;
import com.heima.ocmcatmanagement.domain.dto.ChangePasswordDTO;
import com.heima.ocmcatmanagement.domain.dto.LoginFromDTO;
import com.baomidou.mybatisplus.extension.service.IService;
import com.heima.ocmcatmanagement.entity.Admin;
import com.heima.ocmcatmanagement.entity.Result;

/**
 * <p>
 * 管理员表 服务类
 * </p>
 *
 * @author computer114514
 * @since 2026-04-01
 */
public interface IAdminService extends IService<Admin> {
    /**
     * 登录方法，传入用户名和密码，定义DTO
     * @return
     */
    Result login(LoginFromDTO loginFromDTO) throws Exception;

    Result logout();

    Result changePassword(ChangePasswordDTO changePasswordDTO);

    Result checkToken();

    Result getAdminList(Integer page, AdminQueryParamDTO adminQueryParamDTO);

    Result changeAdminStatus(Integer id, Integer status);

    Result addAdmin(AddAdminDTO adminDTO);

    Result modifyAdmin(Integer id, AddAdminDTO adminDTO);

    Result deleteAdmin(Integer id);
}
