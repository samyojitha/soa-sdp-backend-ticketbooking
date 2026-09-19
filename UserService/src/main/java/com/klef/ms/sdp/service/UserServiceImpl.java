package com.klef.ms.sdp.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.klef.ms.sdp.dto.LoginRequest;
import com.klef.ms.sdp.dto.UserRequest;
import com.klef.ms.sdp.dto.UserResponse;
import com.klef.ms.sdp.entity.Role;
import com.klef.ms.sdp.entity.User;
import com.klef.ms.sdp.repository.UserRepository;
import com.klef.ms.sdp.security.JwtUtil;

@Service
public class UserServiceImpl implements UserService, UserDetailsService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public UserServiceImpl(
            UserRepository repository,
            PasswordEncoder passwordEncoder,
            JwtUtil jwtUtil) {

        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    // =========================
    // REGISTER USER
    // =========================
    @Override
    public UserResponse saveUser(UserRequest request) {

        // Check duplicate email
        if (repository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered");
        }

        // Check duplicate contact
        if (repository.findByContact(request.getContact()).isPresent()) {
            throw new RuntimeException("Contact number already registered");
        }

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());

        // Encrypt password using BCrypt
        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        user.setContact(request.getContact());

        // Set role
        if (request.getRole() == null
                || request.getRole().isBlank()) {

            user.setRole(Role.USER);

        } else {

            user.setRole(
                    Role.valueOf(
                            request.getRole().toUpperCase()
                    )
            );
        }

        User savedUser = repository.save(user);

        return convertToResponse(savedUser, null);
    }

    // =========================
    // GET ALL USERS
    // =========================
    @Override
    public List<UserResponse> getAllUsers() {

        return repository.findAll()
                .stream()
                .map(user -> convertToResponse(user, null))
                .collect(Collectors.toList());
    }

    // =========================
    // GET USER BY ID
    // =========================
    @Override
    public UserResponse getUserById(Long id) {

        User user = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found with ID: " + id
                        )
                );

        return convertToResponse(user, null);
    }

    // =========================
    // UPDATE USER
    // =========================
    @Override
    public UserResponse updateUser(
            Long id,
            UserRequest request) {

        User user = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found with ID: " + id
                        )
                );

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setContact(request.getContact());

        // Update role if provided
        if (request.getRole() != null
                && !request.getRole().isBlank()) {

            user.setRole(
                    Role.valueOf(
                            request.getRole().toUpperCase()
                    )
            );
        }

        // Update password only if provided
        if (request.getPassword() != null
                && !request.getPassword().isBlank()) {

            user.setPassword(
                    passwordEncoder.encode(
                            request.getPassword()
                    )
            );
        }

        User updatedUser = repository.save(user);

        return convertToResponse(updatedUser, null);
    }

    // =========================
    // DELETE USER
    // =========================
    @Override
    public void deleteUser(Long id) {

        if (!repository.existsById(id)) {

            throw new RuntimeException(
                    "User not found with ID: " + id
            );
        }

        repository.deleteById(id);
    }

    // =========================
    // LOGIN
    // =========================
    @Override
    public UserResponse userLogin(LoginRequest request) {

        User user = repository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Invalid email or password"
                        )
                );

        // Check encrypted password
        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {

            throw new RuntimeException(
                    "Invalid email or password"
            );
        }

        // Convert User to Spring Security UserDetails
        UserDetails userDetails =
                org.springframework.security.core.userdetails.User
                        .withUsername(user.getEmail())
                        .password(user.getPassword())
                        .authorities(
                                new SimpleGrantedAuthority(
                                        "ROLE_" +
                                        user.getRole().name()
                                )
                        )
                        .build();

        // Generate JWT
        String token = jwtUtil.generateToken(userDetails);

        return convertToResponse(user, token);
    }

    // =========================
    // LOAD USER FOR JWT FILTER
    // =========================
    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        User user = repository.findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException(
                                "User not found with email: " + email
                        )
                );

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getEmail())
                .password(user.getPassword())
                .authorities(
                        new SimpleGrantedAuthority(
                                "ROLE_" +
                                user.getRole().name()
                        )
                )
                .build();
    }

    // =========================
    // CONVERT USER TO RESPONSE
    // =========================
    private UserResponse convertToResponse(
            User user,
            String token) {

        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .contact(user.getContact())
                .role(user.getRole().name())
                .token(token)
                .build();
    }
}