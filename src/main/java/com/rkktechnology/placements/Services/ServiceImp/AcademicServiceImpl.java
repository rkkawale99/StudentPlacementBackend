package com.rkktechnology.placements.Services.ServiceImp;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rkktechnology.placements.Entity.Academics;
import com.rkktechnology.placements.Entity.Student;
import com.rkktechnology.placements.Exceptions.ResourceNotFoundException;
import com.rkktechnology.placements.Repository.AcademicsRepository;
import com.rkktechnology.placements.Repository.ProjectRep;
import com.rkktechnology.placements.Repository.StudentRepository;
import com.rkktechnology.placements.ResObj.AcademicResponse;
import com.rkktechnology.placements.Services.AcademicService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AcademicServiceImpl implements AcademicService {

    private final AcademicsRepository academicsRepository;
    private final StudentRepository studentRepository;
    private final ModelMapper mapper;

    @Override
    public AcademicResponse saveAcademic(Academics request) {

        if (request.getStudent() == null || request.getStudent().getId() == null) {
            throw new ResourceNotFoundException("Student is required.");
        }

        Student student = studentRepository.findById(request.getStudent().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        Academics academics = academicsRepository
                .findByStudentId(student.getId())
                .orElse(new Academics());

        academics.setStudent(student);
        academics.setCollegeName(request.getCollegeName());
        academics.setCurrentYear(request.getCurrentYear());
        academics.setSscPercentage(request.getSscPercentage());
        academics.setHscPercentage(request.getHscPercentage());
        academics.setLinkedinUrl(request.getLinkedinUrl());
        academics.setGithubUrl(request.getGithubUrl());
        academics.setResumeFile(request.getResumeFile());

        Academics saved = academicsRepository.save(academics);

        return mapper.map(saved, AcademicResponse.class);
    }

    @Override
    public AcademicResponse getAcademicByStudent(Long studentId) {

        Academics academics = academicsRepository.findByStudentId(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Academic details not found."));

        return mapper.map(academics, AcademicResponse.class);
    }

}
