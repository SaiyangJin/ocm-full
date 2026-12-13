package com.heima.admin.controller;

import com.heima.admin.domain.dto.*;
import com.heima.common.annotate.RequirePermission;
import com.heima.common.entity.Result;
import com.heima.admin.service.IAdminService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 管理员表 前端控制器
 * </p>
 *
 * @author computer114514
 * @since 2026-04-01
 */
@RestController
@RequestMapping("/admin")
public class AdminController {
    @Resource
    private IAdminService adminService;

    @PostMapping("/login")
    public Result login(@RequestBody LoginFromDTO loginFromDTO) throws Exception {
        return adminService.login(loginFromDTO);
    }

    @PostMapping("/logout")
    @RequirePermission(ruleName = "logout",desc="登出接口",level = 0)
    public Result logout(){
        return adminService.logout();
    }

    @PostMapping("/changePassword")
    @RequirePermission(ruleName = "changePassword",desc="修改密码接口",level = 0)
    public Result changePassword(@RequestBody ChangePasswordDTO changePasswordDTO){
        return adminService.changePassword(changePasswordDTO);
}
    @PostMapping("/checkToken")
    public Result checkToken(){
        return adminService.checkToken();
    }

    @GetMapping("/getAdmin/{id}")
    @RequirePermission(ruleName = "getAdmin",desc="获取一个管理员",level = 0)
    public Result getAdmin(@PathVariable Integer id){
        return adminService.getAdmin(id);
    }

    @GetMapping("/getAdminList/{page}")
    @RequirePermission(ruleName = "getAdminList",desc="获取用户列表",level = 0)
    public Result getAdminList(@PathVariable Integer page, AdminQueryParamDTO adminQueryParamDTO){
        return adminService.getAdminList(page,adminQueryParamDTO);
    }
    @PostMapping("/addAdmin")
    @RequirePermission(ruleName = "addAdmin",desc="新增管理员",level = 1)
    public Result addAdmin(@RequestBody AddAdminDTO adminDTO){
        return adminService.addAdmin(adminDTO);
    }

    @PostMapping("/changeAdminStatus/{id}")
    @RequirePermission(ruleName = "changeAdminStatus",desc="修改管理员权限",level = 1)
    public Result changeAdminStatus(@PathVariable Integer id,Integer status){
        return adminService.changeAdminStatus(id,status);
    }
    @PostMapping("/modifyAdmin/{id}")
    @RequirePermission(ruleName = "modifyAdmin",desc="修改管理员数据",level = 1)
    public Result modifyAdmin(@PathVariable Integer id,@RequestBody AddAdminDTO adminDTO){
        return adminService.modifyAdmin(id,adminDTO);
    }
    @PostMapping("/deleteAdmin/{id}")
    @RequirePermission(ruleName = "deleteAdmin",desc="删除管理员",level = 1)
    public Result deleteAdmin(@PathVariable Integer id){
        return adminService.deleteAdmin(id);
    }

    @GetMapping("/getByRoleId/{id}")
    Result getAdminByRoleId(@PathVariable Integer id){
        return adminService.getAdminByRoleId(id);
    };









}
