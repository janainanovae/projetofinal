package com.logitrack.authservice.service;

import com.logitrack.authservice.entity.UserAuth;
import com.logitrack.authservice.repository.UserAuthRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserAuthRepository repository;

    @InjectMocks
    private AuthService service;

    @Test
    void deveCriarRegistroComSucesso() {
        UserAuth salvo = new UserAuth("REF-01", "ATIVO");
        when(repository.save(any(UserAuth.class))).thenReturn(salvo);

        UserAuth resultado = service.criar("REF-01", "ATIVO");

        assertEquals("REF-01", resultado.getReferencia());
        assertEquals("ATIVO", resultado.getStatus());
        verify(repository).save(any(UserAuth.class));
    }
}
