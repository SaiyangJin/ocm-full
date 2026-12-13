package com.heima.ocmcatmanagement.service;

import com.heima.ocmcatmanagement.domain.dto.ChangeCategoryDTO;
import com.heima.ocmcatmanagement.entity.ImageCategory;
import com.baomidou.mybatisplus.extension.service.IService;
import com.heima.ocmcatmanagement.entity.Result;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author computer114514
 * @since 2026-04-19
 */
public interface IImageCategoryService extends IService<ImageCategory> {


    Result getCategoryList(Integer page, Integer limit);

    Result addCategoryList(String name, Double order);

    Result changeCategoryList(Integer id, ChangeCategoryDTO changeCategoryDTO);

    Result deleteCategoryList(Integer id);
}
