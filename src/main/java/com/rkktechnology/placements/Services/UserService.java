package com.rkktechnology.placements.Services;

import java.util.List;

import com.rkktechnology.placements.ResObj.UserResponse;

public interface UserService {

    UserResponse getUserById(Long id);

    List<UserResponse> getAllUsers();

    void deleteUser(Long id);
}
