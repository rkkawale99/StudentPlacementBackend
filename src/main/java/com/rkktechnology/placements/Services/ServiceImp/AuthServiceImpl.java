package com.rkktechnology.placements.Services.ServiceImp;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.rkktechnology.placements.Entity.Role;
import com.rkktechnology.placements.Entity.User;
import com.rkktechnology.placements.Exceptions.BadRequestException;
import com.rkktechnology.placements.Exceptions.UnauthorizedException;
import com.rkktechnology.placements.Mapper.UserMapper;
import com.rkktechnology.placements.Repository.UserRepository;
import com.rkktechnology.placements.ResObj.AuthResponse;
import com.rkktechnology.placements.ResObj.UserResponse;
import com.rkktechnology.placements.Security.CustomUserDetailsService;
import com.rkktechnology.placements.Security.JwtService;
import com.rkktechnology.placements.Services.AuthService;
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository rep;

    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private UserMapper mapper;
    
    @Autowired
    private JwtService jwtService;
    
    @Autowired
    private final CustomUserDetailsService customUserDetailsService;

    @Override
    public AuthResponse login(User loginRequest) {

        if (loginRequest.getEmail() == null || loginRequest.getEmail().isBlank()) {
            throw new BadRequestException("Email is required");
        }

        if (loginRequest.getPassword() == null || loginRequest.getPassword().isBlank()) {
            throw new BadRequestException("Password is required");
        }

        User user = rep.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new UnauthorizedException("Invalid Email"));

        if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            throw new UnauthorizedException("Invalid Password");
        }
        
//        UserDetails userDetails =
//                new org.springframework.security.core.userdetails.User(
//
//                        user.getEmail(),
//
//                        user.getPassword(),
//
//                        Collections.emptyList()
//
//                );
        
        UserDetails userDetails =
                customUserDetailsService.loadUserByUsername(
                        loginRequest.getEmail());
        
        String token = jwtService.generateToken(userDetails);
        

        return AuthResponse.builder()

                .token(token)

                .role(user.getRole().name())

                .userId(user.getId())

                .message("Login Successful")

                .build();
    }

    @Override
    public UserResponse registerStudent(User request) {

        validateUser(request);

        if (rep.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email already exists");
        }

        request.setPassword(passwordEncoder.encode(request.getPassword()));
        request.setRole(Role.STUDENT);
        request.setStatus(false);

        User saved = rep.save(request);

        return mapper.getRes(saved);
    }

    @Override
    public UserResponse registerCompany(User request) {

        validateUser(request);

        if (rep.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email already exists");
        }

        request.setPassword(passwordEncoder.encode(request.getPassword()));
        request.setRole(Role.COMPANY);
        request.setStatus(true);

        User saved = rep.save(request);

        return mapper.getRes(saved);
    }
    
    @Override
    public UserResponse registerAdmin(User request) {

        validateUser(request);

        if (rep.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email already exists");
        }

        request.setPassword(passwordEncoder.encode(request.getPassword()));
        request.setRole(Role.ADMIN);
        request.setStatus(true); // or false if admin approval is required

        User saved = rep.save(request);

        return mapper.getRes(saved);
    }

    @Override
    public void changePassword(Long userId,
                               String oldPassword,
                               String newPassword) {

        User user = rep.findById(userId)
                .orElseThrow(() -> new BadRequestException("User not found"));

        if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
            throw new BadRequestException("Old password is incorrect");
        }

        if (newPassword.length() < 6) {
            throw new BadRequestException("Password must contain at least 6 characters");
        }

        user.setPassword(passwordEncoder.encode(newPassword));

        rep.save(user);
    }

    private void validateUser(User user) {

        if (user.getName() == null || user.getName().isBlank()) {
            throw new BadRequestException("Name is required");
        }

        if (user.getEmail() == null || user.getEmail().isBlank()) {
            throw new BadRequestException("Email is required");
        }

        if (!user.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new BadRequestException("Invalid Email Format");
        }

        if (user.getPassword() == null || user.getPassword().isBlank()) {
            throw new BadRequestException("Password is required");
        }

        if (user.getPassword().length() < 6) {
            throw new BadRequestException("Password must contain at least 6 characters");
        }
    }
}