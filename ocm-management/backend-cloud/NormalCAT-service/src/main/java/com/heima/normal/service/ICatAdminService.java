package com.heima.normal.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.heima.common.entity.Result;
import com.heima.normal.domain.dto.AdminCatDTO;
import com.heima.normal.entity.CatAdmin;


/**
 * <p>
 *  服务类
 * </p>
 *
 * @author computer114514
 * @since 2026-04-12
 */
public interface ICatAdminService extends IService<CatAdmin> {

    Result addCat(AdminCatDTO adminCatDTO);

//    Result getRandomCat();
}
