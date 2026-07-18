package com.rkktechnology.placements.Controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.rkktechnology.placements.Entity.ApplicationStatus;
import com.rkktechnology.placements.ResObj.ApplicationResponse;
import com.rkktechnology.placements.Response.SuccessResponse;
import com.rkktechnology.placements.Services.ApplicationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
public class ApplicationController {

    private final ApplicationService applicationService;

    // Student applies for a job
    @PostMapping("/apply")
    public ResponseEntity<SuccessResponse<ApplicationResponse>> applyJob(
            @RequestParam Long studentId,
            @RequestParam Long jobId) {

        ApplicationResponse response = applicationService.applyJob(studentId, jobId);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        SuccessResponse.<ApplicationResponse>builder()
                                .status(HttpStatus.CREATED.value())
                                .message("Job applied successfully")
                                .data(response)
                                .build()
                );
    }

    // Get all applications of a student
    @GetMapping("/student/{studentId}")
    public ResponseEntity<SuccessResponse<List<ApplicationResponse>>> getApplicationsByStudent(
            @PathVariable Long studentId) {

        List<ApplicationResponse> responses =
                applicationService.getApplicationsByStudent(studentId);

        return ResponseEntity.ok(
                SuccessResponse.<List<ApplicationResponse>>builder()
                        .status(HttpStatus.OK.value())
                        .message("Student applications fetched successfully")
                        .data(responses)
                        .build()
        );
    }

      // Get all applications of a student
    @GetMapping("/company")
    public ResponseEntity<SuccessResponse<List<ApplicationResponse>>> getApplicationsByCompany() {

        List<ApplicationResponse> responses =
                applicationService.getApplicationsByCompany();

        return ResponseEntity.ok(
                SuccessResponse.<List<ApplicationResponse>>builder()
                        .status(HttpStatus.OK.value())
                        .message("Student applications fetched successfully")
                        .data(responses)
                        .build()
        );
    }



    // Get all applications for a job
    @GetMapping("/job/{jobId}")
    public ResponseEntity<SuccessResponse<List<ApplicationResponse>>> getApplicationsByJob(
            @PathVariable Long jobId) {

        List<ApplicationResponse> responses =
                applicationService.getApplicationsByJob(jobId);

        return ResponseEntity.ok(
                SuccessResponse.<List<ApplicationResponse>>builder()
                        .status(HttpStatus.OK.value())
                        .message("Job applications fetched successfully")
                        .data(responses)
                        .build()
        );
    }

      // Get all applications for a job
    @GetMapping("/job/sorted/{jobId}")
    public ResponseEntity<SuccessResponse<List<ApplicationResponse>>> getFilterdApplicationsByJob(
            @PathVariable Long jobId) {

        List<ApplicationResponse> responses =
                applicationService.getSortedApplicationsByJob(jobId);

        return ResponseEntity.ok(
                SuccessResponse.<List<ApplicationResponse>>builder()
                        .status(HttpStatus.OK.value())
                        .message("Job applications fetched successfully")
                        .data(responses)
                        .build()
        );
    }

    // Update application status
    @PutMapping("/{applicationId}/status")
    public ResponseEntity<SuccessResponse<String>> updateStatus(
            @PathVariable Long applicationId,
            @RequestParam ApplicationStatus status) {

        applicationService.updateApplicationStatus(applicationId, status);

        return ResponseEntity.ok(
                SuccessResponse.<String>builder()
                        .status(HttpStatus.OK.value())
                        .message("Application status updated successfully")
                        .data("Status updated successfully")
                        .build()
        );
    }
}