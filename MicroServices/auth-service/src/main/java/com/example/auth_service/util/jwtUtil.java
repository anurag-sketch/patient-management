package com.example.auth_service.util;

import io.jsonwebtoken.Jwt;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.security.SignatureException;
import java.util.Base64;
import java.util.Date;

@Configuration
public class jwtUtil {

    //Key just ensures that the token is coming from our end. This is needed for security purposes.
    private final Key secretKey;

    public jwtUtil(@Value("${jwt.secret}") String secret) {
        byte[] keyBytes = Base64.getDecoder().decode(secret.getBytes(StandardCharsets.UTF_8));
        this.secretKey = Keys.hmacShaKeyFor(keyBytes);
    }

    public String generateToken(String email, String role) {
        return Jwts.builder()
                .subject(email)
                .claim("role", role)
                        .issuedAt(new Date())
                        .expiration(new Date(System.currentTimeMillis() + 86400000)) // Token valid for 1 day
                .signWith(secretKey)
                .compact();
    }


    public void validateToken(String token) {
      try {
          Jwts.parser().verifyWith((SecretKey) secretKey)
                  .build()
                  .parseClaimsJws(token);
      } catch (JwtException e) {
          throw new JwtException("Invalid JWT token", e);
      }

    }
}
