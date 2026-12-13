package com.heima.ocmcatmanagement.controller;

import com.heima.ocmcatmanagement.annotate.RequirePermission;
import com.heima.ocmcatmanagement.domain.dto.AddCategoryDTO;
import com.heima.ocmcatmanagement.entity.Menu;
import com.heima.ocmcatmanagement.entity.Result;
import com.heima.ocmcatmanagement.service.IMenuService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author computer114514
 * @since 2026-04-09
 */
@RestController
@RequestMapping("/menu")
public class MenuController {
    @Resource
    private IMenuService iMenuService;

    @GetMapping("/getInfo")
    @RequirePermission(ruleName = "getInfo",desc="获取信息接口",level = 0)
    public Result getInfo(){
        return iMenuService.getInfo();
    }
    @GetMapping("/getMenuPage/{page}")
    @RequirePermission(ruleName = "getMenuPage",desc="获取菜单",level = 0)
    public Result getMenuPage(@PathVariable Integer page){
        return iMenuService.getMenuPage(page);
    }
    @PostMapping("/addMenu")
    @RequirePermission(ruleName = "addMenu",desc="添加菜單",level = 2)
    public Result addMenu(@RequestBody Menu menu){
        return iMenuService.addMenu(menu);
    }
    @PostMapping("/changeMenu/{id}")
    @RequirePermission(ruleName = "changeMenu",desc="添加菜單",level = 2)
    public Result changeMenu(@PathVariable Integer id,@RequestBody Menu menu){
        return iMenuService.changeMenu(id,menu);
    }
    @PostMapping("/deleteMenu/{id}")
    @RequirePermission(ruleName = "deleteMenu",desc="删除菜单",level = 2)
    public Result deleteMenu(@PathVariable Integer id){
        return iMenuService.deleteMenu(id);
    }
    @PostMapping("/changeMenuStatus/{id}")
    @RequirePermission(ruleName = "changeMenuStatus",desc="修改菜单状态",level = 1)
    public Result changeAdminStatus(@PathVariable Integer id,Integer status){
        return iMenuService.changeMenuStatus(id,status);
    }
}
