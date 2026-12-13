package com.github.computer114514.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.github.computer114514.domain.dto.QueryUserDTO;
import com.github.computer114514.domain.dto.loginFromDTO;
import com.github.computer114514.domain.enity.User;
import com.github.computer114514.domain.vo.LoginVO;
import com.github.computer114514.domain.enity.Result;
import com.github.computer114514.domain.vo.PageQueryVO;
import com.github.computer114514.domain.vo.UserVO;

public interface UserService extends IService<User> {
    User findUserByUsername(String username);

    Result<LoginVO> passwordLogin(loginFromDTO loginFromDTO);

    Result<Void> sendCode(String phone);

    Result<LoginVO> codeLogin(loginFromDTO loginFromDTO);

    Result<PageQueryVO<UserVO>> queryUser(QueryUserDTO queryUserDTO);

    Result<UserVO> queryUserById(Integer id);
}

