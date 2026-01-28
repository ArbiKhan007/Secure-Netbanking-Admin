package com.example.adminservice.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.List;

@Component
public class JwtUtil {
    private final SecretKey secretKey;

    public JwtUtil(@Value("${secret}") String secret){
        this.secretKey=Keys.hmacShaKeyFor(secret.getBytes());
    }

    Long validityInSeconds=3600000L;//1 hr

    //token generation
    public String encryptToken(String adminId, List<String> roles){
        return
                Jwts.builder()
                        .subject(adminId)
                        .claim("roles", roles)
                        .expiration(new Date(System.currentTimeMillis()+validityInSeconds))
                        .signWith(secretKey)
                        .issuedAt(new Date())
                        .compact();
    }

    //claim extraction
    public String extractUserId(String token){
        return parseClaims(token).getSubject();
    }

    public List<String> extractRoles(String token){
        return parseClaims(token).get("roles", List.class);
    }

    //token validation
    public boolean isValidToken(String token){
        try{
            parseClaims(token);
            return true;
        }catch (JwtException | IllegalArgumentException e){
            return false;
        }
    }

    //internal
    private Claims parseClaims(String token){
        return Jwts.parser().verifyWith(secretKey).build().parseSignedClaims(token).getPayload();
    }
}
