package com.rkktechnology.placements.Controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.rkktechnology.placements.Entity.ApplicationStatus;
import com.rkktechnology.placements.Entity.InterviewStatus;
import com.rkktechnology.placements.Entity.Interviews;
import com.rkktechnology.placements.ResObj.InterviewResponse;
import com.rkktechnology.placements.Response.SuccessResponse;
import com.rkktechnology.placements.Services.InterviewService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/interviews")
@RequiredArgsConstructor
public class InterviewController {

    private final InterviewService interviewService;

    @PostMapping
    public ResponseEntity<SuccessResponse<InterviewResponse>> create(
            @RequestBody Interviews request) {

        InterviewResponse interview = interviewService.scheduleInterview(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        SuccessResponse.<InterviewResponse>builder()
                                .status(HttpStatus.CREATED.value())
                                .message("Interview scheduled successfully")
                                .data(interview)
                                .build()
                );
    }

    @PutMapping("/{id}")
    public ResponseEntity<SuccessResponse<InterviewResponse>> update(
            @PathVariable Long id,
            @RequestBody Interviews request) {

        InterviewResponse interview = interviewService.updateInterview(id, request);

        return ResponseEntity.ok(
                SuccessResponse.<InterviewResponse>builder()
                        .status(HttpStatus.OK.value())
                        .message("Interview updated successfully")
                        .data(interview)
                        .build()
        );
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<SuccessResponse<List<InterviewResponse>>> getByStudent(
            @PathVariable Long studentId) {

        List<InterviewResponse> interviews =
                interviewService.getInterviewsByStudent(studentId);

        return ResponseEntity.ok(
                SuccessResponse.<List<InterviewResponse>>builder()
                        .status(HttpStatus.OK.value())
                        .message("Student interviews fetched successfully")
                        .data(interviews)
                        .build()
        );
    }

     @GetMapping("/company")
    public ResponseEntity<SuccessResponse<List<InterviewResponse>>> getByCompany() {

        List<InterviewResponse> interviews =
                interviewService.getInterviewsByCompany();

        return ResponseEntity.ok(
                SuccessResponse.<List<InterviewResponse>>builder()
                        .status(HttpStatus.OK.value())
                        .message("Company interviews fetched successfully")
                        .data(interviews)
                        .build()
        );
    }

    
    // Update interview status
    @PutMapping("/{interviewid}/status")
    public ResponseEntity<SuccessResponse<String>> updateStatus(
            @PathVariable Long interviewid,
            @RequestParam InterviewStatus status) {

        interviewService.updateInterviewStatus(interviewid, status);

        return ResponseEntity.ok(
                SuccessResponse.<String>builder()
                        .status(HttpStatus.OK.value())
                        .message("Interview status updated successfully")
                        .data("Status updated successfully")
                        .build()
        );
    }
}