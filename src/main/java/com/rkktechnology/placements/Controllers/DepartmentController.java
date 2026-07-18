package com.rkktechnology.placements.Controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.rkktechnology.placements.Entity.Department;
import com.rkktechnology.placements.ResObj.DepartmentResponse;
import com.rkktechnology.placements.Response.SuccessResponse;
import com.rkktechnology.placements.Services.DepartmentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    @GetMapping
    public ResponseEntity<SuccessResponse<List<DepartmentResponse>>> getAll() {

        List<DepartmentResponse> departments = departmentService.getAllDepartments();

        return ResponseEntity.ok(
                SuccessResponse.<List<DepartmentResponse>>builder()
                        .status(HttpStatus.OK.value())
                        .message("Departments fetched successfully")
                        .data(departments)
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<SuccessResponse<DepartmentResponse>> getById(@PathVariable Long id) {

        DepartmentResponse department = departmentService.getDepartmentById(id);

        return ResponseEntity.ok(
                SuccessResponse.<DepartmentResponse>builder()
                        .status(HttpStatus.OK.value())
                        .message("Department fetched successfully")
                        .data(department)
                        .build()
        );
    }

    @PostMapping("/create")
    public ResponseEntity<SuccessResponse<DepartmentResponse>> create(
            @RequestBody Department request) {

        DepartmentResponse department = departmentService.createDepartment(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        SuccessResponse.<DepartmentResponse>builder()
                                .status(HttpStatus.CREATED.value())
                                .message("Department created successfully")
                                .data(department)
                                .build()
                );
    }

    @PutMapping("/{id}")
    public ResponseEntity<SuccessResponse<DepartmentResponse>> update(
            @PathVariable Long id,
            @RequestBody Department request) {

        request.setId(id);

        DepartmentResponse department = departmentService.updateDepartment(request);

        return ResponseEntity.ok(
                SuccessResponse.<DepartmentResponse>builder()
                        .status(HttpStatus.OK.value())
                        .message("Department updated successfully")
                        .data(department)
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<SuccessResponse<Void>> delete(@PathVariable Long id) {

        departmentService.deleteDepartment(id);

        return ResponseEntity.ok(
                SuccessResponse.<Void>builder()
                        .status(HttpStatus.OK.value())
                        .message("Department deleted successfully")
                        .data(null)
                        .build()
        );
    }
}