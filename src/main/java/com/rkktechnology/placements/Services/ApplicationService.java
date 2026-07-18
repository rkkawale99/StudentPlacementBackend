package com.rkktechnology.placements.Services;

import java.util.List;

import com.rkktechnology.placements.Entity.ApplicationStatus;
import com.rkktechnology.placements.ResObj.ApplicationResponse;

public interface ApplicationService {

    ApplicationResponse applyJob(Long studentId, Long jobId);

    List<ApplicationResponse> getApplicationsByStudent(Long studentId);

    List<ApplicationResponse> getApplicationsByJob(Long jobId);

    void updateApplicationStatus(Long applicationId, ApplicationStatus status);

    public List<ApplicationResponse> getSortedApplicationsByJob(Long jobId);

    public List<ApplicationResponse> getApplicationsByCompany();
}
