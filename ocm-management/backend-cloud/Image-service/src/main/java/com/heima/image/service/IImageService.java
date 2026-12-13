package com.heima.image.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.heima.common.domain.dto.DeleteByBatchIdDTO;
import com.heima.common.entity.Result;
import com.heima.image.domain.dto.ImageUpdateDTO;
import com.heima.image.entity.Image;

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
