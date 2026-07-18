package com.rkktechnology.placements.Controllers;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.rkktechnology.placements.Entity.Admin;
import com.rkktechnology.placements.ResObj.AdminResponse;
import com.rkktechnology.placements.ResObj.StudentResponse;
import com.rkktechnology.placements.Response.SuccessResponse;
import com.rkktechnology.placements.Services.AdminService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/admins")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    // Create Admin Profile
    @PostMapping
    public ResponseEntity<SuccessResponse<AdminResponse>> createAdmin(@RequestBody Admin admin) {

        AdminResponse response = adminService.updateAdmin(admin);

        return ResponseEntity.status(HttpStatus.CREATED)
        		.body( SuccessResponse.<AdminResponse>builder()
                                .status(HttpStatus.CREATED.value())
                                .message("Admin profile created successfully.")
                                .data(response)
                                .build());
                
    }



    // Approve Student
    @PutMapping("/approve-student/{studentId}")
    public ResponseEntity<SuccessResponse<StudentResponse>> approveStudent(
            @PathVariable Long studentId) {

        StudentResponse student = adminService.approveStudent(studentId);

        return ResponseEntity.ok(
        		SuccessResponse.<StudentResponse>builder()
                .status(HttpStatus.OK.value())
                .message("Student approved successfully.")
                .data(student)
                .build());
    }
}
