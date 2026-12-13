package com.heima.imageCategory.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.heima.common.entity.Result;
import com.heima.imageCategory.domain.dto.ChangeCategoryDTO;
import com.heima.imageCategory.entity.ImageCategory;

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
