package com.heima.ocmcatmanagement.interceptor;

import com.heima.ocmcatmanagement.entity.JwtProperties;
import com.heima.ocmcatmanagement.utils.JwtUtils;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.concurrent.TimeUnit;

import static com.heima.ocmcatmanagement.constant.RedisConstant.TOKEN_KEY;

//交给spring管理，这样才可以享受自动注入(事务、内存、嵌套自动注入的便捷)。
@Component
public class RefreshTokenInterceptor implements HandlerInterceptor {
    @Resource
    private JwtUtils jwtUtils;
    @Resource
    private StringRedisTemplate stringRedisTemplate;
    @Resource
    private JwtProperties jwtProperties;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //拦截到了请求，该怎么办？
        //1,查看token，如果没有token或者redis中没有这个token，放行;
        String token = request.getHeader("token");
        if(token==null||token.isEmpty()){
            return true;
        }
        //2,解析token
        String userId = jwtUtils.parseToken(token);
        //2.5如果userId是null,那就直接放行。说明token无效。
        if(userId==null||userId.isEmpty()){
            return true;
        }
        //3检查在不在redis中
        String key=TOKEN_KEY+userId;
        String tokenInRedis = stringRedisTemplate.opsForValue().get(key);
        if(tokenInRedis==null||!tokenInRedis.equals(token)){
            return true;
        }
        //4,redis更新过期时间
//        stringRedisTemplate.opsForValue().set(key,token,60, TimeUnit.MINUTES);
        String value = stringRedisTemplate.opsForValue().get("token:admin:1");
        if (value != null) {
            stringRedisTemplate.expire("token:admin:1", 1600000000, TimeUnit.MILLISECONDS);
        }
        //5,放行。
        return true;
    }
}
