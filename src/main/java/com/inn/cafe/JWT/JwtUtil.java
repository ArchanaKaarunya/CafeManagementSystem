package com.inn.cafe.JWT;

import org.springframework.stereotype.Service;

import java.util.function.Function;

@Service
public class JwtUtil {
    private String secret="ArchanaKaarunya@8134";
    public <T, Claims> T extractClaims(String token, Function <Claims,T> claimsResolver)
    {
        final Claims claims = extractAllClaims( String token);
                return claimsResolver.apply(claims);
    }
    public Claims extractAllClaims(String token) {
        return JwtUtil.parser().setSigning(secret);
    }

    private static Object parser() {
    }
}
