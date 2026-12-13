package com.heima.ocmcatmanagement.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.heima.ocmcatmanagement.domain.dto.ChangeCategoryDTO;
import com.heima.ocmcatmanagement.domain.vo.ImageCategoryResponseVO;
import com.heima.ocmcatmanagement.domain.vo.ImageCategoryVO;
import com.heima.ocmcatmanagement.domain.vo.PageVO;
import com.heima.ocmcatmanagement.entity.Image;
import com.heima.ocmcatmanagement.entity.ImageCategory;
import com.heima.ocmcatmanagement.entity.Result;
import com.heima.ocmcatmanagement.mapper.ImageCategoryMapper;
import com.heima.ocmcatmanagement.service.IImageCategoryService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.heima.ocmcatmanagement.constant.AdminConstant.UPDATE_ERROR;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author computer114514
 * @since 2026-04-19
 */
@Service
public class ImageCategoryServiceImpl extends ServiceImpl<ImageCategoryMapper, ImageCategory> implements IImageCategoryService {
    @Resource
    private ImageCategoryMapper imageCategoryMapper;
    @Override
    public Result getCategoryList(Integer page, Integer limit) {
        //1,创建分页对象Page
        Page<ImageCategory> imageCategoryPage = new Page<>(page, limit);
        //2,调用mapper里的selectPage()方法,传入page和条件。

        //3,条件就是排序，按order排
        Long count = imageCategoryMapper.selectCount(new LambdaQueryWrapper<>());
        LambdaQueryWrapper<ImageCategory> imageCategoryLambdaQueryWrapper = new LambdaQueryWrapper<ImageCategory>().orderByAsc(ImageCategory::getCategoryOrder);
        Page<ImageCategory> imageCategoryListPage = imageCategoryMapper.selectPage(imageCategoryPage,imageCategoryLambdaQueryWrapper);
        //2.5剥离Page对象里的数据
        List<ImageCategory> imageCategoryList = imageCategoryListPage.getRecords();
        //3，防止敏感处理转化。
        List<ImageCategoryVO> imageCategoryVOList = imageCategoryList.stream().map
                (imageCategory -> BeanUtil.copyProperties(imageCategory, ImageCategoryVO.class)).toList();
        //4,完成分页，封装返回
        PageVO<ImageCategoryVO> imageCategoryPageVO = new PageVO<>();
        imageCategoryPageVO.setRecords(imageCategoryVOList);
        imageCategoryPageVO.setCount(count);

        return Result.success(imageCategoryPageVO);
    }

    @Override
    public Result addCategoryList(String name, Double order) {
        ImageCategory imageCategory = new ImageCategory();
        imageCategory.setName(name);
        //1,计算出加入的次序。
        double categoryOrder=order;
        //1.1有没有
        ImageCategory OriginimageCategory = getOne(new LambdaQueryWrapper<ImageCategory>().eq(ImageCategory::getCategoryOrder, order));
        //2,如果有，处理order后插入
        if(OriginimageCategory!=null){
            //下一个次序
            Double categoryOrderNext = getOne(new LambdaQueryWrapper<ImageCategory>()
                    .gt(ImageCategory::getCategoryOrder, order)
                    .orderByAsc(ImageCategory::getCategoryOrder).last("limit 1"))
                    .getCategoryOrder();
            //最终要插入的order
            categoryOrder = (categoryOrderNext + OriginimageCategory.getCategoryOrder()) / 2;
        }
        imageCategory.setCategoryOrder(categoryOrder);
        imageCategoryMapper.insert(imageCategory);

        return Result.success();
    }

    @Override
    public Result changeCategoryList(Integer id, ChangeCategoryDTO changeCategoryDTO) {

        Double order = changeCategoryDTO.getOrder();
        String name = changeCategoryDTO.getName();

        //确定最终位置的逻辑
        double categoryOrder=order;
        //2,依据id找到分类
        ImageCategory OriginimageCategory = getOne(new LambdaQueryWrapper<ImageCategory>().eq(ImageCategory::getCategoryOrder, order));
        //3,如果有，处理order后插入
        if(OriginimageCategory!=null){
            //下一个次序
            Double categoryOrderNext = getOne(new LambdaQueryWrapper<ImageCategory>()
                    .gt(ImageCategory::getCategoryOrder, order)
                    .orderByAsc(ImageCategory::getCategoryOrder).last("limit 1"))
                    .getCategoryOrder();
            //最终要插入的order
            categoryOrder = (categoryOrderNext + OriginimageCategory.getCategoryOrder()) / 2;
        }
        boolean update = update(new LambdaUpdateWrapper<ImageCategory>()
                .eq(ImageCategory::getId, id)
                .set(ImageCategory::getName, name)
                .set(ImageCategory::getCategoryOrder, categoryOrder));
        if(!update){
            return Result.error(UPDATE_ERROR);
        }
        return Result.success();

    }

    @Override
    public Result deleteCategoryList(Integer id) {

        //1,根据id删除就行了,mp会自动转化为update你的isDeleted的。
        removeById(id);
        //2,实现伪删除。
        return Result.success();
    }
}
