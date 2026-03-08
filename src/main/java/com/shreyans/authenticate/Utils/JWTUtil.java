package com.shreyans.authenticate.Utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JWTUtil {

  @Value("${jwt.secretKey}")
  String secretKey;

  public String generateToken(String username) {

    return Jwts.builder()
            .setSubject(username)
            .claim("uname", username)
            .setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis() + (86400*1000)))
            .signWith(Keys.hmacShaKeyFor(secretKey.getBytes()))
            .compact();
  }

  public Claims validateToken(String jwtToken) {

    return Jwts.parserBuilder()
            .setSigningKey(secretKey.getBytes())
            .build()
            .parseClaimsJws(jwtToken)
            .getBody();
  }
}
