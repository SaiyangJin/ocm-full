package com.heima.ocmcatmanagement.controller;

import com.heima.ocmcatmanagement.annotate.RequirePermission;
import com.heima.ocmcatmanagement.domain.dto.AdminCatDTO;
import com.heima.ocmcatmanagement.entity.Result;
import com.heima.ocmcatmanagement.service.ICatAdminService;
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
