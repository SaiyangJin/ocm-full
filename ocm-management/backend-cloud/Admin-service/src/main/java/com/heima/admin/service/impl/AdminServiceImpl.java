package com.heima.admin.service.impl;


import cn.hutool.core.bean.BeanUtil;
import com.heima.admin.domain.dto.*;
import com.heima.api.client.RoleClient;
import com.heima.common.entity.Admin;
import com.heima.common.entity.JwtProperties;
import com.heima.common.entity.Result;
import com.heima.common.entity.Role;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.yulichang.wrapper.MPJLambdaWrapper;

import com.heima.admin.domain.vo.AdminPageDTO;
import com.heima.admin.domain.vo.AdminVO;
import com.heima.admin.domain.vo.LoginVO;
import com.heima.common.domain.vo.RoleVO;
import com.heima.admin.mapper.AdminMapper;
import com.heima.admin.service.IAdminService;
import com.heima.common.utils.AdminHolder;
import com.heima.common.utils.ConvertUtil;
import com.heima.common.utils.JwtUtils;
import jakarta.annotation.Resource;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.concurrent.TimeUnit;

import static com.heima.admin.constant.AdminConstant.*;
import static com.heima.common.constant.RedisConstant.TOKEN_KEY;
import static com.heima.common.constant.StatusCodeConstant.BADREQUEST_CODE;
import static com.heima.common.constant.StatusCodeConstant.UNAUTHORIZED_CODE;
/**
 * <p>
 * 管理员表 服务实现类
 * </p>
 *
 * @author computer114514
 * @since 2026-04-01
 */
@Service
public class AdminServiceImpl extends ServiceImpl<AdminMapper, Admin> implements IAdminService {
    @Resource
    private JwtUtils jwtUtils;
    @Resource
    private StringRedisTemplate stringRedisTemplate;
    @Resource
    private AdminHolder adminHolder;
    @Resource
    private AdminMapper adminMapper;
    @Resource
    private JwtProperties jwtProperties;
    @Resource
    private RoleClient roleClient;
    @Resource
    private ConvertUtil convertUtil;


    @Override
    public Result login(LoginFromDTO loginFromDTO) throws Exception {



        //1,获取账密。
        String username = loginFromDTO.getUsername();
        String password = loginFromDTO.getPassword();
        //2,查询用户，验证账号密码。
        LambdaQueryWrapper<Admin> wrapper = new LambdaQueryWrapper<Admin>().eq(Admin::getUsername, username).eq(Admin::getPassword, password);
        Admin admin = this.getOne(wrapper);

        if(admin==null){
            return Result.error(NO_ONE_OR_WRONG_PASSWORD);
        }
        //2.3,放重复登录
        String key=TOKEN_KEY+admin.getId();
        String tokenInRedis = stringRedisTemplate.opsForValue().get(key);
        if(tokenInRedis!=null&&!tokenInRedis.isEmpty()){
            return Result.error(UNAUTHORIZED_CODE,OTHER_SERVICE_LOGIN);
        };
        //2.4，没有token,生成token
        String token = jwtUtils.generateToken(admin);
        //2.5存入redis,设置过期时间，time和timeout时间单位
        stringRedisTemplate.opsForValue().set(key,token,jwtProperties.getExpiration(), TimeUnit.MINUTES);

        //3,封装loginvo，返回基本数据和token
        LoginVO loginVO = BeanUtil.copyProperties(admin, LoginVO.class);
        loginVO.setToken(token);
        //4,返回
        return Result.success(loginVO);

    }
    /**
     * //退出登录
     * @return
     */
    @Override
    public Result logout() {
        //1,从LocalThread获得admin
        Integer adminId = adminHolder.getAdminId();
        Admin admin = getById(adminId);
        AdminDTO adminDTO = BeanUtil.copyProperties(admin, AdminDTO.class);
        //1.5万一拦截器失效了，存储失败。手动判断一下
        if(adminDTO==null){
            return Result.error(UNAUTHORIZED_CODE,DATA_ERROR);
        }
        //2,redis token去除。
        String key=TOKEN_KEY+adminDTO.getId();
        //2.5统一的删除key方法。
        stringRedisTemplate.delete(key);
        return Result.success();
    }

    /**
     * 修改密码
     * @param changePasswordDTO
     * @return
     */
    @Override
    @Transactional
    public Result changePassword(ChangePasswordDTO changePasswordDTO) {
        //0,获取当前用户。
        Integer adminId = adminHolder.getAdminId();
        //万一拦截器失效了，存储失败。手动判断一下
        AdminDTO adminDTO = BeanUtil.copyProperties(getById(adminId), AdminDTO.class);
        if(adminDTO==null){
            return Result.error(UNAUTHORIZED_CODE,DATA_ERROR);
        }
        String username = adminDTO.getUsername();
        //1,提取数据。
        //TODO 密码强度。
        String newPassword = changePasswordDTO.getNewPassword();
        String oldPassword = changePasswordDTO.getOldPassword();
        String newPasswordAgain = changePasswordDTO.getNewPasswordAgain();
        //2,比较两个新密码是否一样，不一样返回
        //TODO 加密密码
        if(!newPassword.equals(newPasswordAgain)){
            return Result.error(NOT_SAME_PASSWORD);
        }
        //3,查询对应用户(currentlocal)和旧密码
        LambdaQueryWrapper<Admin> wrapper = new LambdaQueryWrapper<Admin>().eq(Admin::getUsername, username).eq(Admin::getPassword, oldPassword);
        Admin admin = this.getOne(wrapper);
        //4,不对旧返回。
        if(admin==null){
            return Result.error(BADREQUEST_CODE,WRONG_OLD_PASSWORD);
        }
        //5,对的话修改数据库中的密码。
        LambdaUpdateWrapper<Admin> set = new LambdaUpdateWrapper<Admin>().eq(Admin::getId, admin.getId()).set(Admin::getPassword, newPassword);
        update(set);
        //5.5强制重新登录
        logout();
        //6,返回结果
        return Result.success();
    }

    @Override
    public Result checkToken() {
        //检查token
        return Result.success();
    }

//    @Override
//    public Result getAdminList(Integer page, AdminQueryParamDTO adminQueryParamDTO) {
//        AdminDTO adminDTO = adminHolder.getAdminDTO();
//        Integer role = adminDTO.getRole();
//        if(page==null){
//            return Result.error(PAGE_ERROR);
//        }
//        String keyWord = adminQueryParamDTO.getKeyWord();
//        Integer limit = DEFAULT_LIMIT;
//        if(adminQueryParamDTO.getLimit()!=null){
//            limit=adminQueryParamDTO.getLimit();
//        }
//
//        Page<Admin> adminPage = new Page<>(page, limit);
//        //已经帮你限制数量了，不要手动限制。。
//        Page<Admin> adminListPage = adminMapper.selectPage(adminPage, new LambdaQueryWrapper<Admin>()
//                .like(adminQueryParamDTO.getKeyWord() != null, Admin::getUsername, keyWord)
//                .lt(Admin::getRole, role).orderByDesc(Admin::getUpdateTime));
//
//        //我要获取roles了
//        List<Role> roles = roleMapper.selectList(new LambdaQueryWrapper<Role>());
//        List<RoleVO> roleVOList = roles.stream().map(one -> BeanUtil.copyProperties(one, RoleVO.class)).toList();
//
//
//        AdminPageDTO adminDTOPageVO = new AdminPageDTO();
//        adminDTOPageVO.setRecords(adminDTOPageVO.getRecords());
//        adminDTOPageVO.setCount(adminListPage.getTotal());
//        adminDTOPageVO.setRoles(roleVOList);
//
//
//        return Result.success(adminDTOPageVO);
//    }


    @Override
    public Result getAdminList(Integer page, AdminQueryParamDTO adminQueryParamDTO) {
        Integer adminId = adminHolder.getAdminId();
        //万一拦截器失效了，存储失败。手动判断一下
        AdminDTO adminDTO = BeanUtil.copyProperties(getById(adminId), AdminDTO.class);
        Integer role = adminDTO.getRole();
        if(page==null){
            return Result.error(PAGE_ERROR);
        }
        String keyWord = adminQueryParamDTO.getKeyWord();
        Integer limit = DEFAULT_LIMIT;
        if(adminQueryParamDTO.getLimit()!=null){
            limit=adminQueryParamDTO.getLimit();
        }

        Page<AdminDTO> adminPage = new Page<>(page, limit);
        //已经帮你限制数量了，不要手动限制。。

        MPJLambdaWrapper<Admin> adminLeftJoinRoleWrapper = new MPJLambdaWrapper<Admin>()
                .selectAll(Admin.class)
                //就是查询出admin表的全部字段。
                .selectAs(Role::getName, AdminDTO::getCodeName)
                .selectAs(Role::getId, AdminDTO::getRoleId)
                .selectAs(Role::getLevel, AdminDTO::getRoleLevel)

                //selectAs用于映射字段，后面那个就是别名了
                .like(adminQueryParamDTO.getKeyWord() != null, Admin::getUsername, keyWord)
                .leftJoin(Role.class, Role::getId, Admin::getRoleCode)
                .lt(Admin::getRole, role)
                .orderByDesc(Admin::getUpdateTime);

        Page<AdminDTO> adminDTOListPage = adminMapper.selectJoinPage(adminPage, AdminDTO.class, adminLeftJoinRoleWrapper);

        //或得了page对象之后,转化为VO，注意里面的RoleVO字段需要手动设置
        List<AdminVO> adminVOList = adminDTOListPage.getRecords().stream().map(one -> {
            RoleVO roleVO = new RoleVO();
            roleVO.setId(one.getRoleId());
            roleVO.setName(one.getCodeName());
            roleVO.setLevel(one.getRoleLevel());
            AdminVO adminVO = BeanUtil.copyProperties(one, AdminVO.class);
            adminVO.setRoleVO(roleVO);
            return adminVO;
        }).toList();

        //我要获取roles了
        List<Role> roles = convertUtil.ObjectJSONToList(roleClient.getRoles(), Role.class);
        List<RoleVO> roleVOList = roles.stream().map(one -> BeanUtil.copyProperties(one, RoleVO.class)).toList();

        AdminPageDTO adminDTOPageVO = new AdminPageDTO();
        adminDTOPageVO.setRecords(adminVOList);
        adminDTOPageVO.setCount(adminDTOListPage.getTotal());
        adminDTOPageVO.setRoles(roleVOList);


        return Result.success(adminDTOPageVO);
    }

    @Override
    public Result changeAdminStatus(Integer id, Integer status) {
        LambdaUpdateWrapper<Admin> updateStatusWrapper = new LambdaUpdateWrapper<Admin>().eq(Admin::getId, id).set(Admin::getStatus, status);
        boolean update = update(updateStatusWrapper);
        if(!update){
            return Result.error(UPDATE_ERROR);
        }
        return Result.success();
    }

    @Override
    public Result addAdmin(AddAdminDTO adminDTO) {
        Integer status = adminDTO.getStatus();
        String username = adminDTO.getUsername();
        String password = adminDTO.getPassword();
        Integer roleCode = adminDTO.getRoleCode();
        String avatar = adminDTO.getAvatar();
        Integer role = adminDTO.getRole();


        //新增管理员
        Admin admin = new Admin();
        admin.setUsername(username);
        admin.setPassword(password);
        admin.setAvatar(avatar);
        admin.setRole(role);
        admin.setStatus(status);
        admin.setRoleCode(roleCode);

        int insert = adminMapper.insert(admin);
        if(insert==0){
            return Result.error("插入失败");
        }
        return Result.success();
    }

    @Override
    public Result modifyAdmin(Integer id, AddAdminDTO adminDTO) {
        Integer status = adminDTO.getStatus();
        String username = adminDTO.getUsername();
        String password = adminDTO.getPassword();
        String avatar = adminDTO.getAvatar();
        Integer role = adminDTO.getRoleCode();
        LambdaUpdateWrapper<Admin> updateStatusWrapper = new LambdaUpdateWrapper<Admin>()
                .eq(Admin::getId, id)
                .set(Admin::getStatus, status)
                .set(Admin::getPassword, password)
                .set(Admin::getAvatar, avatar)
                .set(Admin::getUsername,username )
                .set(Admin::getRoleCode,role);

        boolean update = update(updateStatusWrapper);
        if(!update){
            return Result.error(UPDATE_ERROR);
        }
        return Result.success();
    }

    @Override
    public Result deleteAdmin(Integer id) {
        //1,根据id删除就行了,mp会自动转化为update你的isDeleted的。
        removeById(id);
        //2,实现伪删除。
        return Result.success();
    }

    @Override
    public Result getAdmin(Integer id) {
        //获取admin
        Admin admin = getById(id);
        AdminDTO adminDTO = BeanUtil.copyProperties(admin,AdminDTO.class);
        return Result.success(adminDTO);
    }

    @Override
    public Result getAdminByRoleId(Integer roleId) {
        List<Admin> list = lambdaQuery().eq(Admin::getRoleCode, roleId).list();
        return Result.success(list);
    }


}
