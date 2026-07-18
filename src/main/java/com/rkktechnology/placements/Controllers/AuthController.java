package com.rkktechnology.placements.Controllers;

import lombok.RequiredArgsConstructor;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.rkktechnology.placements.Entity.User;
import com.rkktechnology.placements.ResObj.AuthResponse;
import com.rkktechnology.placements.ResObj.UserResponse;
import com.rkktechnology.placements.Response.SuccessResponse;
import com.rkktechnology.placements.Services.AuthService;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<SuccessResponse<AuthResponse>> login(@RequestBody User request) {
    	AuthResponse auth = authService.login(request);
    	SuccessResponse<AuthResponse> res = SuccessResponse.<AuthResponse>builder()
    			.status(HttpStatus.OK.value())
    			.message("Login Successfully")
    			.data(auth)
    			.build();
    	
        return ResponseEntity.ok(res);
    }

    @PostMapping("/register/student")
    public ResponseEntity<SuccessResponse<UserResponse>> registerStudent(@RequestBody User request) {
    	UserResponse auth = authService.registerStudent(request);
    	SuccessResponse<UserResponse> res = SuccessResponse.<UserResponse>builder()
    			.status(HttpStatus.OK.value())
    			.message("Register Successfully")
    			.data(auth)
    			.build();
    	
        return ResponseEntity.ok(res);
    }

    @PostMapping("/register/company")
    public ResponseEntity<SuccessResponse<UserResponse>> registerCompany(@RequestBody User request) {
    	UserResponse auth = authService.registerCompany(request);
    	SuccessResponse<UserResponse> res = SuccessResponse.<UserResponse>builder()
    			.status(HttpStatus.OK.value())
    			.message("Register Successfully")
    			.data(auth)
    			.build();
    	
        return ResponseEntity.ok(res);

    }
    
    @PostMapping("/register/admin")
    public ResponseEntity<SuccessResponse<UserResponse>> registerAdmin(@RequestBody User request) {

        UserResponse response = authService.registerAdmin(request);
        
        SuccessResponse<UserResponse> res = SuccessResponse.<UserResponse>builder()
    			.status(HttpStatus.OK.value())
    			.message("Register Successfully")
    			.data(response)
    			.build();

        return ResponseEntity.ok(res);
    }
    
    @GetMapping("/get")
    public String test() {
    	return "Hello World";
    }

}