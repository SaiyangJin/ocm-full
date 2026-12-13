package com.heima.ocmcatmanagement.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.heima.ocmcatmanagement.domain.dto.AdminCatDTO;
import com.heima.ocmcatmanagement.entity.CatAdmin;
import com.heima.ocmcatmanagement.entity.Result;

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
