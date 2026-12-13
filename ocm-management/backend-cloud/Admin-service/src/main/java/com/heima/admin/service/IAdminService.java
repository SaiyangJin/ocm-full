package com.heima.admin.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.heima.admin.domain.dto.AddAdminDTO;
import com.heima.admin.domain.dto.AdminQueryParamDTO;
import com.heima.admin.domain.dto.ChangePasswordDTO;
import com.heima.admin.domain.dto.LoginFromDTO;
import com.heima.common.entity.Admin;
import com.heima.common.entity.Result;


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

    Result getAdmin(Integer id);

    Result getAdminByRoleId(Integer roleId);
}
