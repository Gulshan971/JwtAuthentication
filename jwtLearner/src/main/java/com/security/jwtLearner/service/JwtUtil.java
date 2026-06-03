package com.security.jwtLearner.service;

import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
    @Value("${JWT_SECRET}")
    private String SECRET_KEY ;

    @Value("${EXPIRATION_MS}")
    private long EXPIRATION_MS ;

    public String generateToken(String username){
        return Jwts.builder()
                   .setSubject(username) 
                   .setIssuedAt(new Date())
                   .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_MS))
                   .signWith(Keys.hmacShaKeyFor(SECRET_KEY.getBytes()),SignatureAlgorithm.HS256) 
                   .compact() ;
    }   
    
    public String extractUsername(String token){
        return Jwts.parserBuilder()
                   .setSigningKey(SECRET_KEY.getBytes())
                   .build()
                   .parseClaimsJws(token) 
                   .getBody()
                   .getSubject();
    }
}
