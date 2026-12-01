package com.logitrack.authservice.service;

import com.logitrack.authservice.entity.UserAuth;
import com.logitrack.authservice.repository.UserAuthRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthService {

    private final UserAuthRepository repository;

    public AuthService(UserAuthRepository repository) {
        this.repository = repository;
    }

    public List<UserAuth> listar() {
        return repository.findAll();
    }

    public UserAuth criar(String referencia, String status) {
        return repository.save(new UserAuth(referencia, status));
    }
}
