package com.rkktechnology.placements.Mapper;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.rkktechnology.placements.Entity.Application;
import com.rkktechnology.placements.Entity.Job;
import com.rkktechnology.placements.ResObj.ApplicationResponse;
import com.rkktechnology.placements.ResObj.StudentResponse;

@Component
public class ApplicationMapper {

    private final ModelMapper mapper;
    private final StudentMapper studentMapper;

    public ApplicationMapper(ModelMapper mapper, StudentMapper studentMapper) {
        this.mapper = mapper;
        this.studentMapper = studentMapper;
    }

    public ApplicationResponse getRes(Application application) {

        if (application == null) {
            return null;
        }

        ApplicationResponse response = new ApplicationResponse();

        response.setId(application.getId());

        if (application.getStudent() != null) {
            StudentResponse studentResponse = studentMapper.getRes(application.getStudent());
            response.setFirstName(studentResponse.getFirstName());
            response.setLastName(studentResponse.getLastName());
            response.setCgpa(studentResponse.getCgpa());
        }

        if (application.getJob() != null) {
            Job j = application.getJob();
            response.setJobId(j.getId());
            response.setCompanyName(j.getCompany().getCompanyName());
            response.setJobRole(j.getJobRole());
            response.setSalaryPackage(j.getSalaryPackage());
            response.setLocation(j.getLocation());
            response.setDes(j.getDescription());
        }
        

        response.setAppliedDate(application.getAppliedDate());

        if (application.getStatus() != null) {
            response.setStatus(application.getStatus().name());
        }
      response.setScore(application.getApplicationScore() == null ? 0 : application.getApplicationScore());

        return response;
    }

    public Application getApplication(ApplicationResponse response) {

        if (response == null) {
            return null;
        }

        return mapper.map(response, Application.class);
    }
}