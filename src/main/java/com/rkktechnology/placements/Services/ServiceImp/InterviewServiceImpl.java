package com.rkktechnology.placements.Services.ServiceImp;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.rkktechnology.placements.Entity.Application;

import com.rkktechnology.placements.Entity.Company;
import com.rkktechnology.placements.Entity.InterviewStatus;
import com.rkktechnology.placements.Entity.Interviews;
import com.rkktechnology.placements.Exceptions.ResourceNotFoundException;
import com.rkktechnology.placements.Mapper.InterviewMapper;
import com.rkktechnology.placements.Repository.ApplicationRepository;
import com.rkktechnology.placements.Repository.CompanyRepository;
import com.rkktechnology.placements.Repository.InterviewRepository;

import com.rkktechnology.placements.ResObj.InterviewResponse;
import com.rkktechnology.placements.Services.InterviewService;


import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InterviewServiceImpl implements InterviewService {

    private final InterviewRepository interviewRepository;
    private final ApplicationRepository applicationRepository;
    private final CompanyRepository comRep;
    private final InterviewMapper mapper;


    @Override
    public InterviewResponse scheduleInterview(Interviews request) {

        Long applicationId = request.getApplication().getId();

        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        request.setApplication(application);

        Interviews interview = interviewRepository.save(request);


        return mapper.getRes(interview);
    }

    @Override
    public InterviewResponse updateInterview(Long id, Interviews request) {

        Interviews interview = interviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Interview not found"));

        if (request.getInterviewDate() != null) {
            interview.setInterviewDate(request.getInterviewDate());
        }

        if (request.getMode() != null) {
            interview.setMode(request.getMode());
        }

        if (request.getMeetingLink() != null) {
            interview.setMeetingLink(request.getMeetingLink());
        }

        if (request.getVenue() != null) {
            interview.setVenue(request.getVenue());
        }

        if (request.getRound() != null) {
            interview.setRound(request.getRound());
        }

        if (request.getStatus() != null) {
            interview.setStatus(request.getStatus());
        }

        interview = interviewRepository.save(interview);


        return mapper.getRes(interview);
    }

    @Override
    public List<InterviewResponse> getInterviewsByStudent(Long studentId) {

        return interviewRepository.findByApplicationStudentId(studentId)
                .stream()
                .map(interview -> mapper.getRes(interview))
                .collect(Collectors.toList());
    }

     @Override
    public List<InterviewResponse> getInterviewsByCompany() {

        String email = CommonImp.getEmail();
        Company c1 = comRep.findByUserEmail(email).orElseThrow(()-> new ResourceNotFoundException("User Not Login"));
        List<Interviews> interviews = interviewRepository.findAll();
       return interviews.stream().filter(c-> c.getApplication().getJob().getCompany() == c1).map(interview -> mapper.getRes(interview)).collect(Collectors.toList());
      
    }

    @Override
    public void updateInterviewStatus(Long interviewId, InterviewStatus status) {

         Interviews interview = interviewRepository.findById(interviewId)
                .orElseThrow(() -> new RuntimeException("Application not found"));
      
        interview.setStatus(status);

        interviewRepository.save(interview);
    }
}