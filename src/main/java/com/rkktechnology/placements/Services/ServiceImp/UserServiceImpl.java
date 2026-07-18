package com.rkktechnology.placements.Services.ServiceImp;

import java.util.List;
import java.util.stream.Collectors;


import org.springframework.stereotype.Service;

import com.rkktechnology.placements.Entity.User;
import com.rkktechnology.placements.Mapper.UserMapper;
import com.rkktechnology.placements.Repository.UserRepository;
import com.rkktechnology.placements.ResObj.UserResponse;
import com.rkktechnology.placements.Services.UserService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper mapper;

    @Override
    public UserResponse getUserById(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        return mapper.getRes(user);
    }

    @Override
    public List<UserResponse> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(user -> mapper.getRes(user))
                .collect(Collectors.toList());
    }

    @Override
    public void deleteUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        userRepository.delete(user);

        // OR Soft Delete
        // user.setStatus(false);
        // userRepository.save(user);
    }
}