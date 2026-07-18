package com.rkktechnology.placements.Services;

import com.rkktechnology.placements.Entity.User;
import com.rkktechnology.placements.ResObj.AuthResponse;
import com.rkktechnology.placements.ResObj.UserResponse;

public interface AuthService {

    AuthResponse login(User loginRequest);

    UserResponse registerStudent(User request);

    UserResponse registerCompany(User request);

    void changePassword(Long userId, String oldPassword, String newPassword);
    
    UserResponse registerAdmin(User request);
}
