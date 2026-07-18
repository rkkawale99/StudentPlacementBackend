package com.rkktechnology.placements.Services;

import com.rkktechnology.placements.Entity.Projects;
import com.rkktechnology.placements.ResObj.ProjectResponse;

public interface ProjectService {

    ProjectResponse saveProject(Projects request);

    ProjectResponse getProjectById(Long id);
}