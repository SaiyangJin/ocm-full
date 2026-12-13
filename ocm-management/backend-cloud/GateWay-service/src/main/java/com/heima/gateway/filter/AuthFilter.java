package com.heima.gateway.filter;

import cn.hutool.core.annotation.Link;
import cn.hutool.json.JSON;
import cn.hutool.json.JSONUtil;
import com.heima.api.client.AdminClient;
import com.heima.common.constant.StatusCodeConstant;
import com.heima.common.entity.Admin;
import com.heima.common.entity.Result;
import com.heima.common.utils.AdminHolder;
import com.heima.common.utils.JwtUtils;
import jakarta.annotation.Resource;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

import static com.heima.common.constant.LoginConstant.UNAUTHORIZED_MESSAGE;
import static com.heima.common.constant.RedisConstant.TOKEN_KEY;
import static com.heima.common.constant.StatusCodeConstant.UNAUTHORIZED_CODE;

@Component
public class AuthFilter implements GlobalFilter, Ordered {
    @Resource
    private JwtUtils jwtUtils;
    @Resource
    private StringRedisTemplate stringRedisTemplate;
    private static final List<String> WHITE_LIST=Arrays.asList("/admin/login",
            "/catAdmin/getRandomCat",
            "/doc.html/**",
            "/v3/api-docs/**",
            "/swagger-ui.html");
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        //先获取请求地址
        String string = exchange.getRequest().getPath().toString();
        //看看有没有白名单
        boolean contains = WHITE_LIST.contains(string);
        //如果在，放行，如果不在，验证
        if(contains){
            //放行逻辑
            return chain.filter(exchange);
        }
        //获取token
        String token = exchange.getRequest().getHeaders().getFirst("token");
        //验证逻辑
        if(token==null||token.isEmpty()){
//            throw new UnAuthorizedException("用户未登录!");
            Result res = Result.error(UNAUTHORIZED_CODE, UNAUTHORIZED_MESSAGE+"没有token");
            return tokenFailed(exchange);
        }
        //4,解析token
        String userId = jwtUtils.parseToken(token);
        if(userId==null||userId.isEmpty()){
            //3.5设置状态码
//            throw new UnAuthorizedException("token错误,用户未登录!");
            Result res = Result.error(UNAUTHORIZED_CODE, UNAUTHORIZED_MESSAGE+"token不对");
//            interceptorUtil.resultIntoResponse(res,response);
            //TODO 这边这个写入res的逻辑，不行了，太麻烦，因为不适配webFlux
            return tokenFailed(exchange);
        }
        //5,redis有没有这个token.
        String key=TOKEN_KEY+userId;
        String tokenInRedis = stringRedisTemplate.opsForValue().get(key);
        if(tokenInRedis==null||!tokenInRedis.equals(token)){
            Result res = Result.error(UNAUTHORIZED_CODE, UNAUTHORIZED_MESSAGE);
//            interceptorUtil.resultIntoResponse(res,response);
            return tokenFailed(exchange);
        }
        // 6,保存到currentLocal中
        //TODO 据说是要及时removeAdmin的
        //这边要加请求头，因为要传递数据（就是userid）
        ServerWebExchange exchangeWithAdminId = exchange.mutate().request(builder -> builder.header("admin-id", userId)).build();
        return chain.filter(exchangeWithAdminId);
        //放行，就是把exchange交换数据传递下去
    }

    @Override
    public int getOrder() {
        return -100;
    }

    public Mono<Void> tokenFailed(ServerWebExchange exchange) {
        //把结果写进response然后放行
        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(HttpStatusCode.valueOf(StatusCodeConstant.UNAUTHORIZED_CODE));

//        interceptorUtil.resultIntoResponse(res,response);
        return response.setComplete();
    }
}
