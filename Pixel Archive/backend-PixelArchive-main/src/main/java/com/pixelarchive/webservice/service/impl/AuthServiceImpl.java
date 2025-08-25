
package com.pixelarchive.webservice.service.impl;

import com.pixelarchive.webservice.dto.AuthRequest;
import com.pixelarchive.webservice.dto.AuthResponse;
import com.pixelarchive.webservice.dto.RegisterRequest;
import com.pixelarchive.webservice.entity.Role;
import com.pixelarchive.webservice.entity.UserEntity;
import com.pixelarchive.webservice.repository.RoleRepository;
import com.pixelarchive.webservice.repository.UserRepository;
import com.pixelarchive.webservice.security.JwtUtil;
import com.pixelarchive.webservice.service.AuthService;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class AuthServiceImpl implements AuthService {
    private final AuthenticationManager authManager;
    private final UserRepository       userRepo;
    private final RoleRepository       roleRepo;
    private final PasswordEncoder      passwordEncoder;
    private final JwtUtil              jwtUtil;

    public AuthServiceImpl(AuthenticationManager authManager,
                           UserRepository userRepo,
                           RoleRepository roleRepo,
                           PasswordEncoder passwordEncoder,
                           JwtUtil jwtUtil) {
        this.authManager     = authManager;
        this.userRepo        = userRepo;
        this.roleRepo        = roleRepo;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil         = jwtUtil;
    }

    @Override
    public AuthResponse login(AuthRequest req) {
        // 1) Early check: if we know the account is locked, bail out:
        userRepo.findByUsername(req.getUsername()).ifPresent(u -> {
            if (u.isLocked()) {
                throw new LockedException("Your account is locked. Please contact support.");
            }
        });

        try {
            // 2) Delegate to Spring AuthManager for username/password check:
            Authentication auth = authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            req.getUsername(),
                            req.getPassword()
                    )
            );

            // 3) Generate JWT & collect roles
            String token = jwtUtil.generateToken(req.getUsername());
            List<String> roles = auth.getAuthorities()
                    .stream()
                    .map(GrantedAuthority::getAuthority)
                    .toList();

            return new AuthResponse(token, roles);

        } catch (LockedException | BadCredentialsException ex) {
            // Let the controller map LockedException → 403, BadCredentials → 401
            throw ex;
        } catch (AuthenticationException ex) {
            // Any other auth failure: treat as bad credentials
            throw new BadCredentialsException("Invalid username or password.", ex);
        }
    }

    @Override
    public void register(RegisterRequest req) {
        if (userRepo.findByUsername(req.getUsername()).isPresent()) {
            throw new RuntimeException("User already exists");
        }

        UserEntity user = new UserEntity();
        user.setUsername(req.getUsername());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setDisplayName(req.getDisplayName());

        Role userRole = roleRepo.findByName("ROLE_USER")
                .orElseThrow(() -> new RuntimeException("Default role not found"));
        user.setRoles(Set.of(userRole));

        userRepo.save(user);
    }
}
