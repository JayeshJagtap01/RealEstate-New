package com.magic.Security;

import java.security.Key;
import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.magic.domain.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;



@Component
public class jwtutil {

    private final Key key;

    public jwtutil(@Value("${app.jwt.secret}") String secret) {
       
        this.key = Keys.hmacShaKeyFor(secret.getBytes());
    }

   
    public String generateResetToken(String email, long minutesValid) {
        long now = System.currentTimeMillis();
        Date expiry = new Date(now + 5 * 60 * 1000);

        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date(now))
                .setExpiration(expiry)
                .claim("type", "PASSWORD_RESET")
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

   
    public boolean isTokenValid(String token) {
        try {
            Jws<Claims> claims =
                    Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);

            String type = claims.getBody().get("type", String.class);
            return "PASSWORD_RESET".equals(type);

        } catch (JwtException | IllegalArgumentException ex) {
            return false;
        }
    }

    
    public String extractEmail(String token) {
        Jws<Claims> claims =
                Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);

        return claims.getBody().getSubject();
    }
    
    
    
   
    
    
    

//
    
 
}