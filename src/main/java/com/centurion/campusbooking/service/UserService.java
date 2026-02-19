package com.centurion.campusbooking.service;

import com.centurion.campusbooking.dto.AuthDtos;
import com.centurion.campusbooking.entity.Role;
import com.centurion.campusbooking.entity.User;
import com.centurion.campusbooking.repository.UserRepository;
import com.centurion.campusbooking.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private AuthenticationManager authenticationManager;

    public AuthDtos.AuthResponse register(AuthDtos.RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole() != null ? request.getRole() : Role.FACULTY);
        user.setStatus(User.Status.ACTIVE);

        userRepository.save(user);

        AuthDtos.LoginRequest loginRequest = new AuthDtos.LoginRequest();
        loginRequest.setEmail(request.getEmail());
        loginRequest.setPassword(request.getPassword());
        return login(loginRequest);
    }

    public AuthDtos.AuthResponse login(AuthDtos.LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        if (authentication.isAuthenticated()) {
            User user = userRepository.findByEmail(request.getEmail()).orElseThrow();
            // Create UserDetails from user
            org.springframework.security.core.userdetails.UserDetails userDetails = 
                    org.springframework.security.core.userdetails.User.builder()
                    .username(user.getEmail())
                    .password(user.getPassword())
                    .roles(user.getRole().name())
                    .build();
            
            String token = jwtUtil.generateToken(userDetails);
            
            AuthDtos.UserDto userDto = new AuthDtos.UserDto(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole().name()
            );

            return new AuthDtos.AuthResponse(token, user.getRole().name(), userDto);
        } else {
            throw new UsernameNotFoundException("Invalid user request");
        }
    }
    public java.util.List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User toggleBlockUser(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        user.setStatus(user.getStatus() == User.Status.ACTIVE ? User.Status.BLOCKED : User.Status.ACTIVE);
        return userRepository.save(user);
    }
}
