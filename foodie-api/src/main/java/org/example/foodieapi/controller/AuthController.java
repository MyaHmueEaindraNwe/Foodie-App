package org.example.foodieapi.controller;

import org.example.foodieapi.dto.LoginDto;
import org.example.foodieapi.dto.RegisterDto;
import org.example.foodieapi.service.AuthService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }
    @PostMapping("/login")
    public String login(@RequestBody LoginDto loginDto) {
        System.out.println("Login=================="+ loginDto);
        return authService.login(loginDto);
    }
    @PostMapping("/register")
    public String register(@RequestBody RegisterDto registerDto) {
        String responseString = authService.register(registerDto);
        return responseString;
    }
}
