package com.studyplanner.studyplanner.services;

import com.studyplanner.studyplanner.dto.*;
import com.studyplanner.studyplanner.models.User;
import com.studyplanner.studyplanner.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {

    private final UserRepository repo;

    public AuthService(UserRepository repo) {
        this.repo = repo;
    }

    public Map<String, Object> register(RegisterRequest req) {
        Map<String, Object> res = new HashMap<>();

        if (repo.existsByEmail(req.getEmail())) {
            res.put("success", false);
            res.put("message", "Email sudah terdaftar");
            return res;
        }

        User user = new User();
        user.setName(req.getName());
        user.setEmail(req.getEmail());
        user.setPassword(req.getPassword());

        repo.save(user);

        res.put("success", true);
        res.put("message", "Register berhasil");

        return res;
    }

    public Map<String, Object> login(LoginRequest req) {
        Map<String, Object> res = new HashMap<>();

        User user = repo.findByEmail(req.getEmail());

        if (user == null) {
            res.put("success", false);
            res.put("message", "Email tidak ditemukan");
            return res;
        }

        if (!user.getPassword().equals(req.getPassword())) {
            res.put("success", false);
            res.put("message", "Password salah");
            return res;
        }

        res.put("success", true);
        res.put("message", "Login berhasil");
        res.put("userId", user.getId());
        res.put("name", user.getName());
        res.put("email", user.getEmail());

        return res;
    }
}