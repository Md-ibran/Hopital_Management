package com.talibansari0104.HospitalManagementSystem.security;

import com.talibansari0104.HospitalManagementSystem.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class AuthUtils {
    @Value("${jwt.secretKey}")
    private String  secretKey;

    private SecretKey getSecretKey(){
        return Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
    }

    public String genrateAccessToken(User user){
        Map<String, String> map = new HashMap<>();
        map.put("userId", user.getId().toString());
        return Jwts.builder()
                .setSubject(user.getUsername())
                .setClaims(map)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000*60*10))
                .signWith(getSecretKey())
                .compact();
    }

    public String getUsernameFromToken(String token) {
       Claims claims = Jwts.parserBuilder()
                .setSigningKey(getSecretKey())   // same key used in signing
                .build()
                .parseClaimsJws(token)
                .getBody();
       return claims.getSubject();
    }
}
