package com.peizheng.gateway.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;

public class JwtUtils {

    // 这个密钥必须与user-service中的密钥保持一致
    private static final String SECRET_KEY = "your-secret-key";

    public static Claims getClaimsFromToken(String token) {
        return Jwts.parser()
                .setSigningKey(SECRET_KEY)
                .parseClaimsJws(token)
                .getBody();
    }

    public static String getUserIdFromToken(String token) {
        return getClaimsFromToken(token).getSubject();
    }
}
