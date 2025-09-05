package com.skillsync.backend;


import com.skillsync.backend.model.Role;
import com.skillsync.backend.model.User;
import com.skillsync.backend.repository.UserRepository;
import com.skillsync.backend.service.UserService;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class UserServiceTest {

    @Test
    void testGetUserByEmail() {
        UserRepository userRepo = mock(UserRepository.class);
        User user = new User();
        user.setEmail("test@example.com");
        user.setRole(new Role());

        when(userRepo.findByEmail("test@example.com")).thenReturn(Optional.of(user));

        UserService userService = new UserService(userRepo);
        User result = userService.getUserByEmail("test@example.com");

        assertEquals("test@example.com", result.getEmail());
    }
}