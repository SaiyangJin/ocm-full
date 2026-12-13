package com.heima.common.interceptor;


import cn.hutool.core.bean.BeanUtil;
import com.github.yulichang.annotation.Condition;
import com.heima.common.domain.dto.AdminDTO;
import com.heima.common.entity.Result;

import com.heima.common.utils.AdminHolder;
import com.heima.common.utils.JwtUtils;
import com.heima.common.utils.interceptorUtil;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.DispatcherServlet;
import org.springframework.web.servlet.HandlerInterceptor;

import static com.heima.common.constant.LoginConstant.UNAUTHORIZED_MESSAGE;
import static com.heima.common.constant.RedisConstant.TOKEN_KEY;
import static com.heima.common.constant.StatisticConstant.FORBIDDEN;
import static com.heima.common.constant.StatusCodeConstant.UNAUTHORIZED_CODE;


@Component
@ConditionalOnClass(DispatcherServlet.class)
public class AdminInfoInterceptor implements HandlerInterceptor {

    @Resource
    private AdminHolder adminHolder;


    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //这个时候拦截器就要看有没有用户信息了。
        //获取存储的id
        String adminId = request.getHeader("admin-id");
        if(adminId==null){
            return false;
        }
//        //检查是否是僵尸账号和错误账号。
//        Result admin = adminClient.getAdmin(Integer.valueOf(adminId));
//        Object data = admin.getData();
//        AdminDTO adminDTO = BeanUtil.copyProperties(data, AdminDTO.class);
//        if(adminDTO.getStatus().equals(FORBIDDEN)){
//            return false;
//        }
        adminHolder.saveAdminId(Integer.valueOf(adminId));
        return true;
    }
}
