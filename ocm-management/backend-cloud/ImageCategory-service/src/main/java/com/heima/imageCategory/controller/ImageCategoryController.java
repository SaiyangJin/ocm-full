package com.heima.imageCategory.controller;


import com.heima.common.annotate.RequirePermission;
import com.heima.common.entity.Result;
import com.heima.imageCategory.domain.dto.AddCategoryDTO;
import com.heima.imageCategory.domain.dto.ChangeCategoryDTO;
import com.heima.imageCategory.service.IImageCategoryService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author computer114514
 * @since 2026-04-19
 */
@RestController
@RequestMapping("/imageCategory")
public class ImageCategoryController {
    @Resource
    private IImageCategoryService iImageCategoryService;

    @GetMapping("/getCategoryList/{page}")
    @RequirePermission(ruleName = "getCategoryList",desc="得到分类列表",level = 0)
    public Result getCategoryList(@PathVariable Integer page, @RequestParam Integer limit){
        return iImageCategoryService.getCategoryList(page,limit);
    }
    @PostMapping("/addCategoryList")
    @RequirePermission(ruleName = "getCategoryList",desc="得到分类列表",level = 0)
    public Result getCategoryList(@RequestBody AddCategoryDTO addCategory){
        return iImageCategoryService.addCategoryList(addCategory.getName(),addCategory.getOrder());
    }
    @PostMapping("/changeCategoryList/{id}")
    @RequirePermission(ruleName = "changeCategoryList",desc="修改分类列表",level = 1)
    public Result changeCategoryList(@PathVariable Integer id,@RequestBody ChangeCategoryDTO changeCategory){
        return iImageCategoryService.changeCategoryList(id,changeCategory);
    }
    @PostMapping("/deleteCategoryList/{id}")
    @RequirePermission(ruleName = "deleteCategoryList",desc="删除分类列表",level = 1)
    public Result deleteCategoryList(@PathVariable Integer id){
        return iImageCategoryService.deleteCategoryList(id);
    }

}
