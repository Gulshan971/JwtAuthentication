package com.security.jwtLearner.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.security.jwtLearner.model.JwtResponse;
import com.security.jwtLearner.model.LoginRequest;
import com.security.jwtLearner.service.JwtUtil;


@RestController
@RequestMapping("/auth")
public class AuthController {
    // Constructor injection
    private final JwtUtil jwtUtil ;
    public AuthController(JwtUtil jwtUtil){
        this.jwtUtil = jwtUtil ;
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest){
        if(!"password".equals(loginRequest.getPassword())){
            return ResponseEntity.status(401).body("Invalid Credentials") ;

        }
        String token = jwtUtil.generateToken(loginRequest.getUsername()) ;
        return ResponseEntity.status(200).body(new JwtResponse(token)) ;
    }
}
