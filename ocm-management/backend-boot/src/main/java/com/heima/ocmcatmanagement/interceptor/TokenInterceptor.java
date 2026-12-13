package com.heima.ocmcatmanagement.interceptor;

import com.heima.ocmcatmanagement.entity.Admin;
import com.heima.ocmcatmanagement.entity.Result;
import com.heima.ocmcatmanagement.service.IAdminService;
import com.heima.ocmcatmanagement.utils.AdminHolder;
import com.heima.ocmcatmanagement.utils.JwtUtils;
import com.heima.ocmcatmanagement.utils.interceptorUtil;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import static com.heima.ocmcatmanagement.constant.LoginConstant.UNAUTHORIZED_MESSAGE;
import static com.heima.ocmcatmanagement.constant.RedisConstant.TOKEN_KEY;
import static com.heima.ocmcatmanagement.constant.StatusCodeConstant.UNAUTHORIZED_CODE;

@Component
public class TokenInterceptor implements HandlerInterceptor {
    @Resource
    private JwtUtils jwtUtils;
    @Resource
    private StringRedisTemplate stringRedisTemplate;
    @Resource
    private AdminHolder adminHolder;
    @Resource
    private IAdminService iAdminService;
    @Resource
    private interceptorUtil interceptorUtil;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //1,第二个拦截器，纯纯就是判断token有无得了，有token的被刷新了，没token的啥也没干。关键我不拦截登录请求。
        //2,从request获取token。
        String token = request.getHeader("token");
        //3,如果有错误，拦截，返回401.这就需要调用response了。
        if(token==null||token.isEmpty()){
//            throw new UnAuthorizedException("用户未登录!");
            Result res = Result.error(UNAUTHORIZED_CODE, UNAUTHORIZED_MESSAGE+"没有token");
            interceptorUtil.resultIntoResponse(res,response);
            return false;
        }
        //4,解析token
        String userId = jwtUtils.parseToken(token);
        if(userId==null||userId.isEmpty()){
            //3.5设置状态码
//            throw new UnAuthorizedException("token错误,用户未登录!");
            Result res = Result.error(UNAUTHORIZED_CODE, UNAUTHORIZED_MESSAGE+"token不对");
            interceptorUtil.resultIntoResponse(res,response);
            return false;
        }
        //5,redis有没有这个token.
        String key=TOKEN_KEY+userId;
        String tokenInRedis = stringRedisTemplate.opsForValue().get(key);
        if(tokenInRedis==null||!tokenInRedis.equals(token)){
            Result res = Result.error(UNAUTHORIZED_CODE, UNAUTHORIZED_MESSAGE);
            interceptorUtil.resultIntoResponse(res,response);
            return false;
        }
        // 6,保存到currentLocal中
        //TODO 据说是要及时removeAdmin的
        Admin admin = iAdminService.getById(userId);
        adminHolder.saveAdminDTO(admin);
        return true;
    }
}
