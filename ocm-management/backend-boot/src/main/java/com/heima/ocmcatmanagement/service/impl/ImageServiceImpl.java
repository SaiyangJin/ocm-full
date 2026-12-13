package com.heima.ocmcatmanagement.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.heima.ocmcatmanagement.domain.dto.DeleteByBatchIdDTO;
import com.heima.ocmcatmanagement.domain.dto.ImageUpdateDTO;
import com.heima.ocmcatmanagement.domain.vo.PageVO;
import com.heima.ocmcatmanagement.domain.vo.imageVO;
import com.heima.ocmcatmanagement.entity.Image;
import com.heima.ocmcatmanagement.entity.ImageCategory;
import com.heima.ocmcatmanagement.entity.Result;
import com.heima.ocmcatmanagement.mapper.ImageMapper;
import com.heima.ocmcatmanagement.service.IImageService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author computer114514
 * @since 2026-04-21
 */
@Service
public class ImageServiceImpl extends ServiceImpl<ImageMapper, Image> implements IImageService {
@Resource
private ImageMapper imageMapper;
    @Override
    public Result getImageList(Integer id, Integer limit, Integer page) {
        Page<Image> imagePage = new Page<>(page,limit);
        //1,获取id的图片信息。
        Page<Image> imagePageInfo = imageMapper.selectPage(imagePage,new LambdaQueryWrapper<Image>().eq(Image::getClassId, id));
        //2,返回
        long total = imagePageInfo.getTotal();
        List<Image> images = imagePageInfo.getRecords();
        List<imageVO> imageVOList = images.stream().map(image ->
                BeanUtil.copyProperties(image, imageVO.class)
        ).toList();
        return Result.success(new PageVO<>(total, imageVOList));
    }

    @Override
    public Result changeImage(Integer id, ImageUpdateDTO imageUpdateDTO) {
        String name = imageUpdateDTO.getName();
        imageMapper.update(new LambdaUpdateWrapper<Image>().set(Image::getName,name).eq(Image::getId,id));
        return Result.success();
    }

    @Override
    public Result deleteImage(DeleteByBatchIdDTO deleteByBatchIdDTO) {
        Integer[] ids = deleteByBatchIdDTO.getIds();
        List<Integer> integers = Arrays.stream(ids).toList();

        imageMapper.deleteByIds(integers);

        return Result.success();
    }

}
