package com.github.computer114514.controller;

import com.github.computer114514.domain.dto.SaveCatDTO;
import com.github.computer114514.domain.enity.Cat;
import com.github.computer114514.domain.enity.Result;
import com.github.computer114514.domain.vo.CatAdminVO;
import com.github.computer114514.domain.vo.CatVO;
import com.github.computer114514.service.Impl.CatServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RestController
@Slf4j
@RequestMapping("/cat")
public class CatController {
    @Autowired
    CatServiceImpl catService;

    @PostMapping("/save")
    public Result<Void> saveCat(@RequestBody SaveCatDTO saveCatDTO){
        return catService.saveCat(saveCatDTO);
    }
    @GetMapping("/get")
    public Result<List<Cat>> getCat(){
        List<Cat> list=catService.getCat();
        return Result.success(list);
    }
    @DeleteMapping("/del/{catId}")
    public Result delCat(@PathVariable String catId){
        return catService.delCat(catId);
    }
    @PutMapping("/update")
    public Result<Void> updateCat(@RequestBody Cat cat){
        catService.updateCat(cat);
        return Result.success();
    }
    @GetMapping("/get/{catId}")
    public Result<Cat> getCatById(@PathVariable String catId){
        Cat cat=catService.getCatById(catId);
        return Result.success(cat);
    }
    @GetMapping("/queryCatByUserId")
    public Result<List<CatVO>> queryCatByUserId(Integer userId){
        return catService.queryCatByUserId(userId);
    }
    @GetMapping("/queryInterCat")
    public Result<List<CatVO>> queryInterCat(Integer targetId) {
        return catService.queryInterCat(targetId);
    }

//    @GetMapping("/getRandomCat")
//    public Result<CatAdminVO> getRandomCat(HttpServletRequest httpServletRequest){
//        return catService.getRandomCat(httpServletRequest);
//    }
    @GetMapping("/getRandomCat")
    public Result<CatAdminVO> getRandomCat(){
        return catService.getRandomCat();
    }
}



