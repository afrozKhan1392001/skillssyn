package com.skillsync.backend;

import com.skillsync.backend.config.JwtUtils;
import com.skillsync.backend.model.Role;
import com.skillsync.backend.model.User;
import com.skillsync.backend.repository.RoleRepository;
import com.skillsync.backend.repository.UserRepository;
import com.skillsync.backend.service.AuthService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class AuthServiceTest {

    @Test
    void testRegisterGeneratesToken() {
        UserRepository userRepo = mock(UserRepository.class);
        RoleRepository roleRepo = mock(RoleRepository.class);
        PasswordEncoder encoder = mock(PasswordEncoder.class);
        JwtUtils jwtUtils = mock(JwtUtils.class);

        Role role = new Role();
        role.setName("USER");

        when(roleRepo.findByName("USER")).thenReturn(Optional.of(role));
        when(jwtUtils.generateToken("test@example.com")).thenReturn("mocked-token");

        AuthService authService = new AuthService(userRepo, roleRepo, encoder, jwtUtils);
        String token = authService.register("Test", "test@example.com", "pass", "USER");

        assertEquals("mocked-token", token);
    }
}