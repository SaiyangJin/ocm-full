package com.heima.role.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.heima.common.annotate.RequirePermission;
import com.heima.common.entity.Result;
import com.heima.role.entity.Role;
import com.heima.role.service.IRoleService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author computer114514
 * @since 2026-04-24
 */
@RestController
@RequestMapping("/role")
public class RoleController {
    @Resource
    private IRoleService iRoleService;
    
    @GetMapping("/getRolesPage/{page}")
    @RequirePermission(ruleName = "getRolePage",desc="获取角色",level = 0)
    public Result getRolePage(@PathVariable Integer page){
        return iRoleService.getRolePage(page);
    }
    @PostMapping("/addRole")
    @RequirePermission(ruleName = "addRole",desc="添加角色",level = 2)
    public Result addRole(@RequestBody Role Role){
        return iRoleService.addRole(Role);
    }
    @PostMapping("/changeRole/{id}")
    @RequirePermission(ruleName = "changeRole",desc="添加角色",level = 2)
    public Result changeRole(@PathVariable Integer id,@RequestBody Role Role){
        return iRoleService.changeRole(id,Role);
    }
    @PostMapping("/deleteRole/{id}")
    @RequirePermission(ruleName = "deleteRole",desc="删除角色",level = 2)
    public Result deleteRole(@PathVariable Integer id){
        return iRoleService.deleteRole(id);
    }
    @PostMapping("/changeRoleStatus/{id}")
    @RequirePermission(ruleName = "changeRoleStatus",desc="修改角色状态",level = 1)
    public Result changeRoleStatus(@PathVariable Integer id,Integer status){
        return iRoleService.changeRoleStatus(id,status);
    }
    @GetMapping("/getRoles")
    @RequirePermission(ruleName = "getRoles",desc="获取角色列表",level = 0)
    public Result getRoles(){
        List<Role> list = iRoleService.lambdaQuery().list();
        return Result.success(list);
    }

}
