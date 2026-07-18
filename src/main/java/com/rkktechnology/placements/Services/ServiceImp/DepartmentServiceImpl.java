package com.rkktechnology.placements.Services.ServiceImp;

import java.util.List;

import org.springframework.stereotype.Service;

import com.rkktechnology.placements.Entity.Admin;
import com.rkktechnology.placements.Entity.Department;
import com.rkktechnology.placements.Entity.User;
import com.rkktechnology.placements.Exceptions.BadRequestException;
import com.rkktechnology.placements.Exceptions.ResourceNotFoundException;
import com.rkktechnology.placements.Mapper.DepartmentMapper;
import com.rkktechnology.placements.Repository.AdminRepository;
import com.rkktechnology.placements.Repository.DepartmentRepository;
import com.rkktechnology.placements.Repository.UserRepository;
import com.rkktechnology.placements.ResObj.DepartmentResponse;
import com.rkktechnology.placements.Services.DepartmentService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository repository;
    private final DepartmentMapper mapper;
    private final UserRepository userRepository;
    private final AdminRepository adminRepository;

    @Override
    @Transactional
    public DepartmentResponse createDepartment(Department request) {

        if (request.getDepartmentName() == null ||
                request.getDepartmentName().trim().isEmpty()) {

            throw new BadRequestException("Department name is required");
        }

        if (repository.existsByDepartmentNameIgnoreCase(request.getDepartmentName())) {

            throw new BadRequestException("Department already exists");
        }

       

        User user = userRepository.findByEmail(CommonImp.getEmail())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));
        System.out.println();
        System.out.println(user.getEmail());

        Admin admin = adminRepository.findByUserId(user.getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Admin profile not found"));

        request.setAdmin(admin);

        Department department = repository.save(request);

        admin.getDepartments().add(department);

        return mapper.getRes(department);
    }

    @Override
    public List<DepartmentResponse> getAllDepartments() {

        return repository.findAll()
                .stream()
                .map(mapper::getRes)
                .toList();
    }

    @Override
    public DepartmentResponse getDepartmentById(Long id) {

        Department department = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Department not found"));

        return mapper.getRes(department);
    }

    @Override
    public void deleteDepartment(Long id) {

        Department department = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Department not found"));

        repository.delete(department);
    }

    @Override
    public DepartmentResponse updateDepartment(Department request) {

        Department department = repository.findById(request.getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Department not found"));

        if (request.getDepartmentName() == null ||
                request.getDepartmentName().trim().isEmpty()) {

            throw new BadRequestException("Department name is required");
        }

        if (!department.getDepartmentName().equalsIgnoreCase(request.getDepartmentName())
                && repository.existsByDepartmentNameIgnoreCase(request.getDepartmentName())) {

            throw new BadRequestException("Department already exists");
        }

        department.setDepartmentName(request.getDepartmentName());

        Department updated = repository.save(department);

        return mapper.getRes(updated);
    }
}