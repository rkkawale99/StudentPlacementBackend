package com.rkktechnology.placements.Services;

import java.util.List;

import com.rkktechnology.placements.Entity.Department;
import com.rkktechnology.placements.ResObj.DepartmentResponse;

public interface DepartmentService {

    DepartmentResponse createDepartment(Department request);

    List<DepartmentResponse> getAllDepartments();

    DepartmentResponse getDepartmentById(Long id);
    
    DepartmentResponse updateDepartment(Department request);

    void deleteDepartment(Long id);
}
