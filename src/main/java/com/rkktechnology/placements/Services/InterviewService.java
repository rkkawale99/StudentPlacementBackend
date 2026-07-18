package com.rkktechnology.placements.Services;

import java.util.List;

import com.rkktechnology.placements.Entity.InterviewStatus;
import com.rkktechnology.placements.Entity.Interviews;
import com.rkktechnology.placements.ResObj.InterviewResponse;

public interface InterviewService {

    InterviewResponse scheduleInterview(Interviews request);

    InterviewResponse updateInterview(Long id, Interviews request);

    List<InterviewResponse> getInterviewsByStudent(Long studentId);

    public List<InterviewResponse> getInterviewsByCompany();
    
    public void updateInterviewStatus(Long interviewId, InterviewStatus status);
}
