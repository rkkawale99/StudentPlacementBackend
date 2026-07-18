package com.rkktechnology.placements.Services;

import java.util.List;

import com.rkktechnology.placements.Entity.Job;
import com.rkktechnology.placements.ResObj.JobResponse;

public interface JobService {

    JobResponse createJob(Job request);

    JobResponse updateJob(Long id, Job request);

    JobResponse getJobById(Long id);

    List<JobResponse> getAllJobs();

    List<JobResponse> getJobsByCompany();

    void setJobStatus(Long jobId, String jobStatus);

     public List<JobResponse> getJobsByStudent(Long StudentId);
    
    void deleteJob(Long id);
}
