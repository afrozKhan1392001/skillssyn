package com.skillsync.backend.service;



import com.skillsync.backend.config.JwtUtils;
import com.skillsync.backend.model.Role;
import com.skillsync.backend.model.User;
import com.skillsync.backend.repository.RoleRepository;
import com.skillsync.backend.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepo;
    private final RoleRepository roleRepo;
    private final PasswordEncoder encoder;
    private final JwtUtils jwtUtils;

    public AuthService(UserRepository userRepo, RoleRepository roleRepo,
                       PasswordEncoder encoder, JwtUtils jwtUtils) {
        this.userRepo = userRepo;
        this.roleRepo = roleRepo;
        this.encoder = encoder;
        this.jwtUtils = jwtUtils;
    }

    public String register(String name, String email, String password, String roleName) {
        Role role = roleRepo.findByName(roleName).orElseThrow(() -> new RuntimeException("Role not found"));
        User user = User.builder()
                .name(name)
                .email(email)
                .password(encoder.encode(password))
                .role(role)
                .build();
        userRepo.save(user);
        return jwtUtils.generateToken(email);
    }

    public String login(String email, String password) {
        User user = userRepo.findByEmail(email).orElseThrow(() -> new RuntimeException("Invalid credentials"));
        if (!encoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }
        return jwtUtils.generateToken(email);
    }
}