package com.example.JWT.DEMO.controller;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.JWT.DEMO.dto.AuthResponse;
import com.example.JWT.DEMO.dto.LoginRequest;
import com.example.JWT.DEMO.dto.RegisterRequest;
import com.example.JWT.DEMO.entity.User;
import com.example.JWT.DEMO.repository.UserRepository;
import com.example.JWT.DEMO.service.JwtService;
import com.example.JWT.DEMO.service.UserService;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final UserService userService;
    private final UserRepository userRepository;   
    
    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
       userService.register(request);
       return "User created";
    }
     
    @PostMapping("/login")  
    public AuthResponse login(@RequestBody LoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
        if(!passwordEncoder.matches(request.getPassword(),user.getPassword())){
            throw new RuntimeException("Invalid password");
        }
        String token = jwtService.generateToken(user.getUsername());
        return new AuthResponse(token);
    }
    @GetMapping("/hello")
    public String hello(){
        return "Jwt implementation";
    }
}