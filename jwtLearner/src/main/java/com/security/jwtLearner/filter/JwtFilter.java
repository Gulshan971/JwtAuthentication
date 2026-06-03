package com.security.jwtLearner.filter;

import java.io.IOException;
import java.util.List;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.security.jwtLearner.service.JwtUtil;

// import io.jsonwebtoken.io.IOException;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {
   private final JwtUtil jwtUtil ;

   public JwtFilter(JwtUtil jwtUtil){
        this.jwtUtil = jwtUtil ;
   }

   @Override 
   public void doFilterInternal(HttpServletRequest req , HttpServletResponse resp ,FilterChain filterChain)throws ServletException , IOException{
    String authHeader = req.getHeader("Authorization") ;
    if(authHeader != null && authHeader.startsWith("Bearer ")){
            String token = authHeader.substring(7);
            String username = jwtUtil.extractUsername(token) ;
            var auth = new UsernamePasswordAuthenticationToken(
                username , null , List.of()
            ) ;
            SecurityContextHolder.getContext().setAuthentication(auth);
    }
        filterChain.doFilter(req, resp);
    }
   }






