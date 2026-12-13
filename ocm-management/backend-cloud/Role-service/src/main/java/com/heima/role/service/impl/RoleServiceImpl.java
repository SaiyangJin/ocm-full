package com.heima.role.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.heima.api.client.AdminClient;
import com.heima.common.domain.vo.PageVO;
import com.heima.common.entity.Admin;
import com.heima.common.entity.Result;
import com.heima.common.utils.ConvertUtil;
import com.heima.role.entity.Role;
import com.heima.role.mapper.RoleMapper;
import com.heima.role.service.IRoleService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.heima.common.constant.AdminConstant.DEFAULT_LIMIT;
import static com.heima.common.constant.AdminConstant.UPDATE_ERROR;
import static com.heima.common.constant.StatisticConstant.NORMAL;
import static com.heima.role.constant.RoleConstant.STILL_EXIST;


/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author computer114514
 * @since 2026-04-24
 */
@Service
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements IRoleService {
    @Resource
    private RoleMapper roleMapper;
    @Resource
    private AdminClient adminClient;
    @Resource
    private ConvertUtil convertUtil;
    @Override
    public Result getRolePage(Integer page) {

        Page<Role> RolePage = new Page<>(page, DEFAULT_LIMIT);

        //3,条件就是排序，按order排
        LambdaQueryWrapper<Role> RoleLambdaQueryWrapper = new LambdaQueryWrapper<Role>().eq(Role::getStatus,NORMAL);
        Page<Role> roleListPage = roleMapper.selectPage(RolePage,RoleLambdaQueryWrapper);
        //2.5剥离Page对象里的数据
        List<Role> roleList = roleListPage.getRecords();
        long total = roleListPage.getTotal();
        //3，防止敏感处理转化。
        PageVO<Role> rolePageVO = new PageVO<>();
        rolePageVO.setRecords(roleList);
        rolePageVO.setCount(total);

        return Result.success(rolePageVO);
    }

    @Override
    public Result addRole(Role role) {
        if(role==null){
            return Result.error("role为空，添加失败");
        }
        roleMapper.insert(role);
        return Result.success();
    }

    @Override
    public Result changeRole(Integer id, Role role) {
        boolean update = update(role, new LambdaUpdateWrapper<Role>().eq(Role::getId, id));
        if(!update){
            return Result.error(UPDATE_ERROR);
        }

        return Result.success();
    }

    @Override
    public Result deleteRole(Integer id) {
        boolean exists = isSomeOneStillInRole(id);
        if(exists){
            return Result.error(5001,STILL_EXIST);
        }
        int i = roleMapper.deleteById(id);
        if(i!=1){
            return Result.error("删除失败");
        }
        return Result.success();
    }

    private boolean isSomeOneStillInRole(Integer id) {
        Result adminByRoleId = adminClient.getAdminByRoleId(id);
        List<Admin> adminList = convertUtil.ObjectJSONToList(adminByRoleId.getData(), Admin.class);
        return adminList!=null&&!adminList.isEmpty();
    }

    @Override
    public Result changeRoleStatus(Integer id, Integer status) {
        boolean exists = isSomeOneStillInRole(id);
        if(exists){
            return Result.error(5001,STILL_EXIST);
        }
        LambdaUpdateWrapper<Role> updateStatusWrapper = new LambdaUpdateWrapper<Role>().eq(Role::getId, id).set(Role::getStatus, status);
        boolean update = update(updateStatusWrapper);
        if(!update){
            return Result.error(UPDATE_ERROR);
        }

        return Result.success();
    }
}
