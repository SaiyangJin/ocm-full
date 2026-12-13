package com.heima.ocmcatmanagement.service;

import com.heima.ocmcatmanagement.entity.Menu;
import com.heima.ocmcatmanagement.entity.Result;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author computer114514
 * @since 2026-04-09
 */
public interface IMenuService extends IService<Menu> {


    Result getInfo();

    Result getMenuPage(Integer page);

    Result addMenu(Menu menu);

    Result changeMenu(Integer id, Menu menu);

    Result deleteMenu(Integer id);

    Result changeMenuStatus(Integer id, Integer status);
}
