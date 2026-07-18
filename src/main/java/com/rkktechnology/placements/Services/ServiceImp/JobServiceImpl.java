package com.rkktechnology.placements.Services.ServiceImp;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.rkktechnology.placements.Entity.Company;
import com.rkktechnology.placements.Entity.Job;
import com.rkktechnology.placements.Mapper.JobMapper;
import com.rkktechnology.placements.Repository.CompanyRepository;
import com.rkktechnology.placements.Repository.JobDriveRepository;
import com.rkktechnology.placements.ResObj.JobResponse;
import com.rkktechnology.placements.Services.JobService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JobServiceImpl implements JobService {

    private final JobDriveRepository jobRepository;
    private final CompanyRepository companyRepository;
    private final JobMapper mapper;

    @Override
    public JobResponse createJob(Job request) {

        String email = CommonImp.getEmail();

        Company company = companyRepository.findByUserEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("Company not found"));

        request.setCompany(company);

        if (request.getStatus() == null) {
            request.setStatus("OPEN");
        }

        Job saved = jobRepository.save(request);

        return getRes(saved);
    }

    @Override
    public JobResponse updateJob(Long id, Job request) {

        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Job not found"));

        if (request.getJobRole() != null) job.setJobRole(request.getJobRole());
        if (request.getDescription() != null) job.setDescription(request.getDescription());
        if (request.getSalaryPackage() != null) job.setSalaryPackage(request.getSalaryPackage());
        if (request.getLocation() != null) job.setLocation(request.getLocation());
        if (request.getMinCgpa() != null) job.setMinCgpa(request.getMinCgpa());
        if (request.getMaxBacklogs() != null) job.setMaxBacklogs(request.getMaxBacklogs());
        if (request.getPassingYear() != null) job.setPassingYear(request.getPassingYear());
        if (request.getRegistrationDeadline() != null) job.setRegistrationDeadline(request.getRegistrationDeadline());
        if (request.getInterviewDate() != null) job.setInterviewDate(request.getInterviewDate());
        if (request.getVacancies() > 0) job.setVacancies(request.getVacancies());
        if (request.getStatus() != null) job.setStatus(request.getStatus());

        Job updated = jobRepository.save(job);



        return getRes(updated);
    }

    // @Override
    // public List<JobResponse> getJobByCompany() {
    //     String email =CommonImp.getEmail();
    //     Company c=companyRepository.findByUserEmail(email).orElseThrow(()-> new EntityNotFoundException("First Register user"));
    //    return c.getJobs().stream()
    //     .map(job-> getRes(job))
    //     .collect(Collectors.toList());
                
    // }

    @Override
    public List<JobResponse> getAllJobs() {

        return jobRepository.findAll()
                .stream()
                .map(job ->getRes(job))
                .collect(Collectors.toList());
    }

    @Override
    public List<JobResponse> getJobsByCompany() {

             String email =CommonImp.getEmail();
        Company c=companyRepository.findByUserEmail(email).orElseThrow(()-> new EntityNotFoundException("First Register user"));
       return c.getJobs().stream()
        .map(job-> getRes(job))
        .collect(Collectors.toList());

        // return jobRepository.findByCompanyId(companyId)
        //         .stream()
        //         .map(job -> getRes(job))
        //         .collect(Collectors.toList());
    }

     //get jobs only which student has not applied 
     @Override
    public List<JobResponse> getJobsByStudent(Long StudentId) {
List<Job> jobs = jobRepository.findAll().stream()
    .filter(job ->
        job.getApplications().stream()
            .noneMatch(app -> app.getStudent().getId().equals(StudentId)))
    .collect(Collectors.toList());           
        return jobs
                .stream()
                .map(job -> mapper.getRes(job))
                .collect(Collectors.toList());
    }

    @Override
    public void setJobStatus(Long jobId, String jobStatus) {

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new EntityNotFoundException("Job not found"));

        job.setStatus(jobStatus);
        jobRepository.save(job);
    }

    public JobResponse getRes(Job job) {
    return JobResponse.builder()
            .id(job.getId())
            .companyName(job.getCompany().getCompanyName())
            .jobRole(job.getJobRole())
            .description(job.getDescription())
            .salaryPackage(job.getSalaryPackage())
            .location(job.getLocation())
            .minCgpa(job.getMinCgpa())
            .maxBacklogs(job.getMaxBacklogs())
            .passingYear(job.getPassingYear())
            .vacancies(job.getVacancies())
            .registrationDeadline(job.getRegistrationDeadline())
            .interviewDate(job.getInterviewDate())
            .status(job.getStatus())
            .build();
}

    @Override
    public JobResponse getJobById(Long id) {
       Job job = jobRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Job not found"));
            return getRes(job);
    }
    @Override
public void deleteJob(Long id) {

    Job job = jobRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Job not found"));

    jobRepository.delete(job);
}
}