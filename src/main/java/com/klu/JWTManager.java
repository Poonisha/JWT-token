package com.klu;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JWTManager {

  private final SecretKey key = 
          Keys.hmacShaKeyFor("mysecretkeymysecretkeymysecretkey12".getBytes());

      // Generate Token
      public String generateToken(String username) {
          return Jwts.builder()
                  .setSubject(username)
                  .setIssuedAt(new Date())
                  .setExpiration(new Date(System.currentTimeMillis() + 60000)) // 1 min
                  .signWith(key)
                  .compact();
      }

      // Validate Token
      public String validateToken(String token) {
          try {
              Claims claims = Jwts.parserBuilder()
                      .setSigningKey(key)
                      .build()
                      .parseClaimsJws(token)
                      .getBody();

              return "Valid Token, Username: " + claims.getSubject();

          } catch (Exception e) {
              return "Invalid Token";
          }
      }
  }


