package com.github.computer114514.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.github.computer114514.domain.dto.SaveCatDTO;
import com.github.computer114514.domain.enity.Cat;
import com.github.computer114514.domain.enity.Result;
import com.github.computer114514.domain.vo.CatAdminVO;
import com.github.computer114514.domain.vo.CatVO;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

public interface CatService extends IService<Cat> {
    public Result saveCat(SaveCatDTO saveCatDTO);

    public List<Cat> getCat();

    Result delCat(String catId);

    void updateCat(Cat cat);

    Cat getCatById(String catId);

    public List<Cat> searchCatsList(Long userId);

    public Result delCat(String  catId, Long userId);

    public void updateCat(Cat cat, Long userId);

    public Cat getCatByIdWrapper(String  catId);

    Result<List<CatVO>> queryCatByUserId(Integer userId);

    Result<List<CatVO>> queryInterCat(Integer targetId);

//    Result<CatAdminVO> getRandomCat(HttpServletRequest httpServletRequest);
    Result<CatAdminVO> getRandomCat();

}
