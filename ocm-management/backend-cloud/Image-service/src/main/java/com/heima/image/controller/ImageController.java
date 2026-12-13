package com.heima.image.controller;


import com.heima.common.annotate.RequirePermission;
import com.heima.common.domain.dto.DeleteByBatchIdDTO;
import com.heima.common.entity.Result;
import com.heima.image.domain.dto.ImageUpdateDTO;
import com.heima.image.service.IImageService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author computer114514
 * @since 2026-04-21
 */
@RestController
@RequestMapping("/image")
public class ImageController {
    @Resource
    private IImageService iImageService;
    @GetMapping("/getImageList/{id}/{page}")
    @RequirePermission(ruleName = "getImageList",desc="获取图像列表",level = 0)
    public Result getImageList(@PathVariable Integer id,@PathVariable Integer page,@RequestParam Integer limit){
        return iImageService.getImageList(id,limit,page);
    }


    @PostMapping("/changeImage/{id}")
    @RequirePermission(ruleName = "changeImage",desc="修改图片",level = 0)
    public Result changeImage(@PathVariable Integer id, @RequestBody ImageUpdateDTO imageUpdateDTO){
        return iImageService.changeImage(id,imageUpdateDTO);
    }


    @PostMapping("/deleteImage")
    @RequirePermission(ruleName = "deleteImage",desc="删除图片",level = 0)
    public Result deleteImageList(@RequestBody DeleteByBatchIdDTO deleteByBatchIdDTO){
        return iImageService.deleteImage(deleteByBatchIdDTO);
    }
}
