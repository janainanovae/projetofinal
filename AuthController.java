package com.logitrack.authservice.controller;

import com.logitrack.authservice.dto.UserAuthRequest;
import com.logitrack.authservice.entity.UserAuth;
import com.logitrack.authservice.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<UserAuth>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @PostMapping
    public ResponseEntity<UserAuth> criar(@RequestBody UserAuthRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.criar(request.referencia(), request.status()));
    }
}
