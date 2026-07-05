package com.project.bus_2.controllers;

import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {
    @GetMapping("/")
    public String home() { return "Bus_2 Running"; }

    @GetMapping("/user")
    public Object user(OAuth2AuthenticationToken auth) {
        return auth.getPrincipal().getAttributes();
    }

    @GetMapping("/login-error")
    public String loginError() { return "Login Failed!"; }
}