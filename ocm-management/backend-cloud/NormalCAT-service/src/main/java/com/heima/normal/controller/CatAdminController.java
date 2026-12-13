package com.heima.normal.controller;


import com.heima.common.annotate.RequirePermission;
import com.heima.common.entity.Result;
import com.heima.normal.domain.dto.AdminCatDTO;
import com.heima.normal.service.ICatAdminService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author computer114514
 * @since 2026-04-12
 */
@RestController
@RequestMapping("/catAdmin")
public class CatAdminController {
    @Resource
    private ICatAdminService iCatAdminService;

    @PostMapping("/addCat")
    @RequirePermission(ruleName = "addCat",desc="添加猫接口",level = 1)
    public Result addCat(@RequestBody AdminCatDTO adminCatDTO) {
        return iCatAdminService.addCat(adminCatDTO);
    }
//    @GetMapping("/getRandomCat")
//    public Result getRandomCat(){
//        return iCatAdminService.getRandomCat();
//    }
}
