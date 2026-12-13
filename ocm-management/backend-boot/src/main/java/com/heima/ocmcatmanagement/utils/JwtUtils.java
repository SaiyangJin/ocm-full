package com.heima.ocmcatmanagement.utils;
import com.heima.ocmcatmanagement.entity.JwtProperties;
import com.heima.ocmcatmanagement.entity.Admin;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
@Component
public class JwtUtils {
    //1,秘钥
    //2,过期时间。
    private SecretKey key;
    private final JwtProperties jwtProperties;

    public JwtUtils(JwtProperties jwtProperties) {
        this.jwtProperties = jwtProperties;
    }


    //3,初始化，秘钥转化为key的方法
    @PostConstruct
    public void toKey(){
        this.key= Keys.hmacShaKeyFor(jwtProperties.getSecret().getBytes());
    }
    //4,生成token方法。
    public String generateToken(Admin admin){
        Date now = new Date();
        Date expire = new Date(now.getTime() + jwtProperties.getExpiration());

        return Jwts.builder()
             .claims()
                .issuedAt(now)
                .expiration(expire)
                .subject(admin.getId().toString())
             .and()
                .signWith(key)
                .compact();
    }
    /**
     * token有效性
     */
    public boolean vaildToken(String token){
        try{
            Jwts.parser().verifyWith(key).build().parseSignedClaims(token);
            return true;
        }catch(Exception e){
            return false;
        }
    }

    /**
     * 解析token
     * @param token
     * @return
     */
    public String parseToken(String token){
        try{
            Claims payload = Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();
            return payload.getSubject();
        }catch(Exception e){
            return null;
        }
    }
}
