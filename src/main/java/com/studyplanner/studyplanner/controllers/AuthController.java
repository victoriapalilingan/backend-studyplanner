package com.studyplanner.studyplanner.controllers;

import com.studyplanner.studyplanner.dto.*;
import com.studyplanner.studyplanner.services.AuthService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public Map<String, Object> register(@RequestBody RegisterRequest req) {
        return service.register(req);
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody LoginRequest req) {
        return service.login(req);
    }

    @GetMapping("/test")
    public String test() {
        return "API OK";
    }
}

