package com.rkktechnology.placements.Controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import com.rkktechnology.placements.ResObj.UserResponse;
import com.rkktechnology.placements.Response.SuccessResponse;
import com.rkktechnology.placements.Services.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    
    @GetMapping("/test")
    public String test() {
    	return "This is Rushikesh";
    }

    @GetMapping
    public ResponseEntity<SuccessResponse<List<UserResponse>>> getAll() {
    	System.out.println("This all users");

        List<UserResponse> users = userService.getAllUsers();

        return ResponseEntity.ok(
                SuccessResponse.<List<UserResponse>>builder()
                        .status(HttpStatus.OK.value())
                        .message("Users fetched successfully")
                        .data(users)
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<SuccessResponse<UserResponse>> getById(
            @PathVariable Long id) {

        UserResponse user = userService.getUserById(id);

        return ResponseEntity.ok(
                SuccessResponse.<UserResponse>builder()
                        .status(HttpStatus.OK.value())
                        .message("User fetched successfully")
                        .data(user)
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<SuccessResponse<String>> delete(
            @PathVariable Long id) {

        userService.deleteUser(id);

        return ResponseEntity.ok(
                SuccessResponse.<String>builder()
                        .status(HttpStatus.OK.value())
                        .message("User deleted successfully")
                        .data("User deleted successfully")
                        .build()
        );
    }
}