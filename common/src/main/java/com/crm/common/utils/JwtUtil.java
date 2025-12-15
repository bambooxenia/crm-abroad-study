package com.crm.common.utils;

import com.crm.common.exception.CrmException;
import com.crm.common.result.ResultCodeEnum;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.util.Date;

public class JwtUtil {
    private static SecretKey secretKey = Keys.hmacShaKeyFor("itTto13Y83hPuD1mkm0tbDgNTav8xyxa".getBytes());

    public static String createToken(Long userId, String userName){

        String jwt = Jwts.builder().setExpiration(new Date(System.currentTimeMillis() + 3600 * 1000)).
                setSubject("LOGIN_USER").
                claim("userId", userId).
                claim("username", userName).signWith(secretKey, SignatureAlgorithm.HS256).compact();
        return jwt;
    }

    public static Claims parseToken(String token){
        if(token == null){
            throw new CrmException(ResultCodeEnum.ADMIN_LOGIN_AUTH);
        }

        try {
            JwtParser jwtParser = Jwts.parserBuilder().setSigningKey(secretKey).build();
            Jws<Claims> claimsJws = jwtParser.parseClaimsJws(token);
            return claimsJws.getBody();
        } catch (ExpiredJwtException e) {
            throw new CrmException(ResultCodeEnum.TOKEN_EXPIRED);
        } catch (JwtException e) {
            throw new CrmException(ResultCodeEnum.TOKEN_INVALID);
        }

    }
    public static String createToken(Long userId, String userName, String role){
        return Jwts.builder()
                .setExpiration(new Date(System.currentTimeMillis() + 3600 * 1000)) // 1小时
                .setSubject("LOGIN_USER")
                .claim("userId", userId)
                .claim("username", userName)
                .claim("role", role)   // 新增
                .signWith(secretKey, SignatureAlgorithm.HS256)
                .compact();
    }

    public static void main(String[] args) {
        System.out.println(createToken(2L, "99999999999"));
    }
}
