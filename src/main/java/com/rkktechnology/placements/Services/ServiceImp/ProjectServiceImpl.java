package com.rkktechnology.placements.Services.ServiceImp;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;


import com.rkktechnology.placements.Entity.Projects;
import com.rkktechnology.placements.Entity.Student;
import com.rkktechnology.placements.Exceptions.ResourceNotFoundException;
import com.rkktechnology.placements.Repository.ProjectRep;
import com.rkktechnology.placements.Repository.StudentRepository;
import com.rkktechnology.placements.ResObj.ProjectResponse;
import com.rkktechnology.placements.Services.ProjectService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRep projectRepository;
    private final StudentRepository studentRepository;
    private final ModelMapper mapper;

    @Override
    public ProjectResponse saveProject(Projects request) {

        if (request.getStudent() == null || request.getStudent().getId() == null) {
            throw new ResourceNotFoundException("Student is required.");
        }

        Student student = studentRepository.findById(request.getStudent().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        request.setStudent(student);

        Projects saved = projectRepository.save(request);

        return mapper.map(saved, ProjectResponse.class);
    }

    @Override
    public ProjectResponse getProjectById(Long id) {

        Projects project = projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found."));

        return mapper.map(project, ProjectResponse.class);
    }

}