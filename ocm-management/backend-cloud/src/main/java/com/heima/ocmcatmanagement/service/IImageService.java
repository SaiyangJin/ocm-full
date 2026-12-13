package com.heima.ocmcatmanagement.service;

import com.heima.ocmcatmanagement.domain.dto.DeleteByBatchIdDTO;
import com.heima.ocmcatmanagement.domain.dto.ImageUpdateDTO;
import com.heima.ocmcatmanagement.entity.Image;
import com.baomidou.mybatisplus.extension.service.IService;
import com.heima.ocmcatmanagement.entity.Result;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author computer114514
 * @since 2026-04-21
 */
public interface IImageService extends IService<Image> {

    Result getImageList(Integer id, Integer limit, Integer page);

    Result changeImage(Integer id, ImageUpdateDTO imageUpdateDTO);

    Result deleteImage(DeleteByBatchIdDTO deleteByBatchIdDTO);
}
