package com.rkktechnology.placements.Controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.rkktechnology.placements.Entity.Job;
import com.rkktechnology.placements.ResObj.JobResponse;
import com.rkktechnology.placements.Response.SuccessResponse;
import com.rkktechnology.placements.Services.JobService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class JobController {

    private final JobService jobService;

    @GetMapping
    public ResponseEntity<SuccessResponse<List<JobResponse>>> getAll() {

        List<JobResponse> jobs = jobService.getAllJobs();

        return ResponseEntity.ok(	
                SuccessResponse.<List<JobResponse>>builder()
                        .status(HttpStatus.OK.value())
                        .message("Jobs fetched successfully")
                        .data(jobs)
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<SuccessResponse<JobResponse>> getById(@PathVariable Long id) {

        JobResponse job = jobService.getJobById(id);

        return ResponseEntity.ok(
                SuccessResponse.<JobResponse>builder()
                        .status(HttpStatus.OK.value())
                        .message("Job fetched successfully")
                        .data(job)
                        .build()
        );
    }

    @GetMapping("/company")
    public ResponseEntity<SuccessResponse<List<JobResponse>>> getByCompany() {

        List<JobResponse> jobs = jobService.getJobsByCompany();

        return ResponseEntity.ok(
                SuccessResponse.<List<JobResponse>>builder()
                        .status(HttpStatus.OK.value())
                        .message("Company jobs fetched successfully")
                        .data(jobs)
                        .build()
        );
    }

    
      @GetMapping("/student/{studentId}")
    public ResponseEntity<SuccessResponse<List<JobResponse>>> getByStudent(@PathVariable Long studentId) {

        List<JobResponse> jobs = jobService.getJobsByStudent(studentId);

        return ResponseEntity.ok(
                SuccessResponse.<List<JobResponse>>builder()
                        .status(HttpStatus.OK.value())
                        .message("Student jobs fetched successfully")
                        .data(jobs)
                        .build()
        );
    }

    

    @PostMapping
    public ResponseEntity<SuccessResponse<JobResponse>> create(
            @RequestBody Job request) {

        JobResponse job = jobService.createJob(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        SuccessResponse.<JobResponse>builder()
                                .status(HttpStatus.CREATED.value())
                                .message("Job created successfully")
                                .data(job)
                                .build()
                );
    }

    @PutMapping("/{id}")
    public ResponseEntity<SuccessResponse<JobResponse>> update(
            @PathVariable Long id,
            @RequestBody Job request) {

        JobResponse job = jobService.updateJob(id, request);

        return ResponseEntity.ok(
                SuccessResponse.<JobResponse>builder()
                        .status(HttpStatus.OK.value())
                        .message("Job updated successfully")
                        .data(job)
                        .build()
        );
    }

    @DeleteMapping("/{id}")
public ResponseEntity<String> deleteJob(@PathVariable Long id) {

    jobService.deleteJob(id);

    return ResponseEntity.ok("Job deleted successfully");
    
}

    @PutMapping("/{jobId}/status")
    public ResponseEntity<SuccessResponse<String>> closeJob(
            @PathVariable Long jobId,
        @RequestParam String jobStatus) {

        jobService.setJobStatus(jobId, jobStatus);

        return ResponseEntity.ok(
                SuccessResponse.<String>builder()
                        .status(HttpStatus.OK.value())
                        .message("Job Status changed successfully")
                        .build()
        );
    }
}