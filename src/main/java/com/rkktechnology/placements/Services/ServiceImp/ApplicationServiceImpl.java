package com.rkktechnology.placements.Services.ServiceImp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


import org.springframework.stereotype.Service;

import com.rkktechnology.placements.Entity.Application;
import com.rkktechnology.placements.Entity.ApplicationStatus;
import com.rkktechnology.placements.Entity.Company;
import com.rkktechnology.placements.Entity.Job;
import com.rkktechnology.placements.Entity.Student;
import com.rkktechnology.placements.Mapper.ApplicationMapper;
import com.rkktechnology.placements.Mapper.JobMapper;
import com.rkktechnology.placements.Repository.ApplicationRepository;
import com.rkktechnology.placements.Repository.CompanyRepository;
import com.rkktechnology.placements.Repository.JobDriveRepository;
import com.rkktechnology.placements.Repository.StudentRepository;

import com.rkktechnology.placements.ResObj.ApplicationResponse;

import com.rkktechnology.placements.Services.ApplicationService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ApplicationServiceImpl implements ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final StudentRepository studentRepository;
    private final JobDriveRepository JobDriveRepository;
    private final CompanyRepository comRep;
    private final ApplicationMapper mapper;
    private final ApplicationScoreService scoreService;
    


    @Override
    public ApplicationResponse applyJob(Long studentId, Long jobId) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Job job = JobDriveRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        if (applicationRepository.existsByStudentIdAndJobId(studentId, jobId)) {
            throw new RuntimeException("Already Applied");
        }

        Application application = new Application();
        application.setStudent(student);
        application.setJob(job);
        application.setStatus(ApplicationStatus.APPLIED);
        application.setAppliedDate(LocalDateTime.now());
        Double score = scoreService.generateScore(student,job);
        application.setApplicationScore(score);
        

        Application saved = applicationRepository.save(application);
        
        

       return mapper.getRes(saved);
    }
@Override
public List<ApplicationResponse> getApplicationsByStudent(Long studentId) {

    if (!studentRepository.existsById(studentId)) {
        throw new EntityNotFoundException("Student not found");
    }

    return applicationRepository.findByStudentId(studentId)
            .stream()
            .map(r->mapper.getRes(r))
            .toList();
}

@Override
public List<ApplicationResponse> getApplicationsByCompany() {
    String email = CommonImp.getEmail();
    Company c = comRep.findByUserEmail(email).orElseThrow(()-> new EntityNotFoundException("Student not found"));
     List<ApplicationResponse> res = new ArrayList<>();
    if(c.getJobs()!= null){
        c.getJobs().stream().map(j-> { res.addAll(j.getApplications().stream().map(a-> mapper.getRes(a)).collect(Collectors.toList())); return null;}).collect(Collectors.toList());   
    }
    return res;
}

  @Override
public List<ApplicationResponse> getApplicationsByJob(Long jobId) {

    if (!JobDriveRepository.existsById(jobId)) {
        throw new EntityNotFoundException("Job not found");
    }

    return applicationRepository.findByJobId(jobId)
            .stream()
            .map(r -> mapper.getRes(r))
            .collect(Collectors.toList());
}

  @Override
public List<ApplicationResponse> getSortedApplicationsByJob(Long jobId) {
    
    Job job = JobDriveRepository.findById(jobId).orElseThrow(()-> new EntityNotFoundException("Job not found"));

    return applicationRepository.findByJobOrderByApplicationScoreDesc(job)
            .stream()
            .map(r -> mapper.getRes(r)) 
            .collect(Collectors.toList());
}

    @Override
    public void updateApplicationStatus(Long applicationId, ApplicationStatus status) {

        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));
      
        application.setStatus(status);

        applicationRepository.save(application);
    }

 
}