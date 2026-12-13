package com.heima.ocmcatmanagement.service.impl;

import com.heima.ocmcatmanagement.entity.User;
import com.heima.ocmcatmanagement.mapper.UserMapper;
import com.heima.ocmcatmanagement.service.IUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author computer114514
 * @since 2026-04-13
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements IUserService {

}
