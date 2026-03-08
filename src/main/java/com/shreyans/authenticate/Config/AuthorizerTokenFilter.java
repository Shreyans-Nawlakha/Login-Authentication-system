package com.shreyans.authenticate.Config;

import com.shreyans.authenticate.Utils.JWTUtil;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;
import java.util.stream.Stream;

@Component
public class AuthorizerTokenFilter extends OncePerRequestFilter {

  @Autowired
  JWTUtil jwtUtil;

  @Override
  protected boolean shouldNotFilter(HttpServletRequest request) {

    String path = request.getServletPath();

    return Stream.of(
            "/noauth"
    ).anyMatch(path::startsWith);
  }

  @Override
  protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

    String header = request.getHeader("Authorization");

    if (header == null || !header.startsWith("Bearer ")) {
      response.setStatus(HttpServletResponse.SC_FORBIDDEN);
      System.out.println("not a valid JWT");
      return;
    }

    String token = header.substring(7);

    try {
      Claims claims = jwtUtil.validateToken(token);

      String unameFromToken = claims.get("uname",String.class);
      String unameFromRequest = request.getParameter("username");

      if(unameFromRequest != null && !unameFromRequest.equals("stdashboard")) {
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        System.out.println("not a valid JWT");
        return;
      }
    }
    catch (Exception e) {
      response.setStatus(HttpServletResponse.SC_FORBIDDEN);
      return;
    }
    filterChain.doFilter(request,response);
  }
}
