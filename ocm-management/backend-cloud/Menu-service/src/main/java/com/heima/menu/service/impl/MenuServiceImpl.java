package com.heima.menu.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSON;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.heima.api.client.AdminClient;
import com.heima.common.domain.dto.AdminDTO;
import com.heima.common.domain.vo.PageVO;
import com.heima.common.entity.PermissionEntity;
import com.heima.common.entity.Result;
import com.heima.common.mapper.PermissionMapper;
import com.heima.common.utils.AdminHolder;
import com.heima.common.utils.ConvertUtil;
import com.heima.menu.domain.vo.MenuAndRuleInfoVO;
import com.heima.menu.domain.vo.MenuVO;
import com.heima.menu.entity.Menu;
import com.heima.menu.mapper.MenuMapper;
import com.heima.menu.service.IMenuService;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import static com.heima.common.constant.AdminConstant.DATA_ERROR;
import static com.heima.common.constant.AdminConstant.UPDATE_ERROR;
import static com.heima.common.constant.StatisticConstant.NORMAL;
import static com.heima.common.constant.StatusCodeConstant.UNAUTHORIZED_CODE;


/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author computer114514
 * @since 2026-04-09
 */
@Service
@RequiredArgsConstructor
public class MenuServiceImpl extends ServiceImpl<MenuMapper, Menu> implements IMenuService {
    @Resource
    private AdminHolder adminHolder;
    @Resource
    private MenuMapper menuMapper;
    @Resource
    private PermissionMapper permissionMapper;
    @Resource
    private ConvertUtil convertUtil;

    private final AdminClient adminClient;
    @Override
    public Result getInfo() {
        //2,依据role筛选菜单（思考点，需要重构数据库）
        //2.1从threahlocal中取出用户role。
        Integer adminId = adminHolder.getAdminId();
        //万一拦截器失效了，存储失败。手动判断一下
        Result admin = adminClient.getAdmin(adminId);
        AdminDTO adminDTO = convertUtil.ObjectJSONToClass(admin.getData(), AdminDTO.class);

        if(adminDTO==null){
            return Result.error(UNAUTHORIZED_CODE,DATA_ERROR);
        }
        Integer role = adminDTO.getRole();
        if(role==null){
            return Result.error("逻辑错误");
        }
        //2.2·wrapper，构建parent_id等于o、null的父菜单数据。
        LambdaQueryWrapper<Menu> topMenuWrapper = new LambdaQueryWrapper<Menu>()
                .and(wrapper->
        {wrapper.eq(Menu::getParentId, 0).or().isNull(Menu::getParentId);})
                .le(Menu::getPermissionLevel, role).eq(Menu::getStatus,NORMAL);
        List<Menu> menus = menuMapper.selectList(topMenuWrapper);
//        query().eq(Menu::getParentId).list();
        ArrayList<MenuVO> menuVOS = new ArrayList<>();
        menus.stream().forEach((menu)->{
            //2.3·foreach一下，每个数据先创建对应menuDTO，封装进去。
            MenuVO menuVO = BeanUtil.copyProperties(menu, MenuVO.class);
            //2.4·在父菜单里面，获取父id。
            Integer id = menu.getId();
            //2.5·找到parentid不为o，null而且role要小于等于用户role，且parentid等于上述id的数据(子菜单)
            LambdaQueryWrapper<Menu> childWrapper = new LambdaQueryWrapper<Menu>().eq(Menu::getParentId, id).le(Menu::getPermissionLevel, role);
            List<Menu> subMenus = menuMapper.selectList(childWrapper);
            List<MenuVO> subMenuVOs = subMenus.stream().map((sub) ->
                    BeanUtil.copyProperties(sub, MenuVO.class)).toList();
            //2.6·封装到menuDTO。
            menuVO.setChild(subMenuVOs);
            menuVOS.add(menuVO);
        });
        List<MenuVO> filteredMenuVOs = menuVOS.stream().filter(menuVO -> !menuVO.getChild().isEmpty()).toList();


        //=======================第二部分=====================
        LambdaQueryWrapper<PermissionEntity> roleWrapper = new LambdaQueryWrapper<PermissionEntity>().le(PermissionEntity::getPermissionLevel, role);
        List<PermissionEntity> permissionEntities = permissionMapper.selectList(roleWrapper);
        List<String> ruleNameList = permissionEntities.stream().map(PermissionEntity::getRuleName).toList();

        //2.7·创建新infoVO对象。
        MenuAndRuleInfoVO infoVO = new MenuAndRuleInfoVO();
        //2.8·整个menuDTO加载到InfoVO里面。
        infoVO.setMenus(filteredMenuVOs);
        infoVO.setRuleNames(ruleNameList);
        //2.9·返回前端需要的InfoVO。
        return Result.success(infoVO);
        //3,封装返回。
    }

    @Override
    public Result getMenuPage(Integer page) {
//        Page<Menu> menuPage = new Page<>(page, 10);
//
//        Page<Menu> menuListPage = menuMapper.selectPage(menuPage, new LambdaQueryWrapper<>());

        LambdaQueryWrapper<Menu> topMenuWrapper = new LambdaQueryWrapper<Menu>().and(wrapper->
        {wrapper.eq(Menu::getParentId, 0).or().isNull(Menu::getParentId);});
        List<Menu> menus = menuMapper.selectList(topMenuWrapper);
//        query().eq(Menu::getParentId).list();
        ArrayList<MenuVO> menuVOS = new ArrayList<>();
        menus.stream().forEach((menu)->{
            //2.3·foreach一下，每个数据先创建对应menuDTO，封装进去。
            MenuVO menuVO = BeanUtil.copyProperties(menu, MenuVO.class);
            //2.4·在父菜单里面，获取父id。
            Integer id = menu.getId();
            //2.5·找到parentid不为o，null而且role要小于等于用户role，且parentid等于上述id的数据(子菜单)
            LambdaQueryWrapper<Menu> childWrapper = new LambdaQueryWrapper<Menu>().eq(Menu::getParentId, id);
            List<Menu> subMenus = menuMapper.selectList(childWrapper);
            List<MenuVO> subMenuVOs = subMenus.stream().map((sub) ->
                    BeanUtil.copyProperties(sub, MenuVO.class)).toList();
            //2.6·封装到menuDTO。
            menuVO.setChild(subMenuVOs);
            menuVOS.add(menuVO);
        });
//        List<MenuVO> filteredMenuVOs = menuVOS.stream().filter(menuVO -> !menuVO.getChild().isEmpty()).toList();

        PageVO<MenuVO> menuPageVO = new PageVO<>();
        menuPageVO.setCount((long) menus.size());
        menuPageVO.setRecords(menuVOS);

        return Result.success(menuPageVO);

    }

    @Override
    public Result addMenu(Menu menu) {
        menuMapper.insert(menu);
        return Result.success();
    }

    @Override
    public Result changeMenu(Integer id, Menu menu) {
        Integer parentId = menu.getParentId();
        String menuName = menu.getMenuName();
        String icon = menu.getIcon();
        Integer permissionLevel = menu.getPermissionLevel();
        String description = menu.getDescription();
        String frontPath = menu.getFrontPath();
        Integer status = menu.getStatus();
        LambdaUpdateWrapper<Menu> updateWrapper = new LambdaUpdateWrapper<Menu>()
                // --- 设置更新字段 (使用三目运算符或布尔值判断是否为空，不为空才更新) ---
                .set(parentId != null, Menu::getParentId, parentId)
                .set(menuName != null && !menuName.isEmpty(), Menu::getMenuName, menuName)
                .set(icon != null, Menu::getIcon, icon)
                .set(permissionLevel != null, Menu::getPermissionLevel, permissionLevel)
                .set(description != null, Menu::getDescription, description)
                .set(frontPath != null, Menu::getFrontPath, frontPath)
                .set(status != null, Menu::getStatus, status)
                .eq(id != null, Menu::getId, id);
        update(updateWrapper);

        return Result.success();
    }

    @Override
    public Result deleteMenu(Integer id) {
        removeById(id);
        return Result.success();
    }

    @Override
    public Result changeMenuStatus(Integer id, Integer status) {
        Menu menu = getById(id);
        Integer parentId = menu.getParentId();
        List<Integer> ids = new LinkedList<>();
        ids.add(id);
        if(parentId==null||parentId==0){
            //父菜单，连坐子菜单
            List<Menu> list = this.lambdaQuery().eq(Menu::getParentId, id).list();
            list.stream().forEach(subMenu->{
                Integer subMenuId = subMenu.getId();
                ids.add(subMenuId);
            });
        }
        LambdaUpdateWrapper<Menu> updateStatusWrapper = new LambdaUpdateWrapper<Menu>()
                .set(Menu::getStatus, status)
                .in(Menu::getId,ids);
        boolean update = update(updateStatusWrapper);
        if(!update){
            return Result.error(UPDATE_ERROR);
        }
        return Result.success();
    }
}
