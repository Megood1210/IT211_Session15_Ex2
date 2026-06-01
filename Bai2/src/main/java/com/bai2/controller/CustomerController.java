package com.bai2.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {
    @GetMapping("/profile")
    public Map<String, Object> profile(Authentication authentication) {
        return Map.of("message", "Truy cập API thành công",
                "username", authentication.getName());
    }
}