package com.heima.menu.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.heima.common.entity.Result;
import com.heima.menu.entity.Menu;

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
