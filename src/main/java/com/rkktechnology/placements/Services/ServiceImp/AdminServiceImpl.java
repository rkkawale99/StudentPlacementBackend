package com.rkktechnology.placements.Services.ServiceImp;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.rkktechnology.placements.Entity.Admin;

import com.rkktechnology.placements.Entity.Student;
import com.rkktechnology.placements.Entity.User;

import com.rkktechnology.placements.Exceptions.ResourceNotFoundException;
import com.rkktechnology.placements.Mapper.StudentMapper;
import com.rkktechnology.placements.Repository.AdminRepository;

import com.rkktechnology.placements.Repository.StudentRepository;
import com.rkktechnology.placements.Repository.UserRepository;
import com.rkktechnology.placements.ResObj.AdminResponse;
import com.rkktechnology.placements.ResObj.StudentResponse;
import com.rkktechnology.placements.Services.AdminService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final AdminRepository adminRepository;
    private final UserRepository userRepository;
    private final StudentRepository studentRepository;
    private final StudentMapper mapper;
@Override
public AdminResponse updateAdmin(Admin request) {

    Authentication authentication = SecurityContextHolder
            .getContext()
            .getAuthentication();

    String email = authentication.getName();
    
    System.out.println("This is " + request);

    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new ResourceNotFoundException("User not found"));

    Admin admin = adminRepository.findByUserEmail(email).orElse(null);
    System.out.println("This is " + admin);

    // Admin profile does not exist -> create it
    if (admin == null) {
        admin = new Admin();
        admin.setUser(user);
        admin.setActive(true);
    }

    if(request != null) {
    	// Update only supplied fields
        if (request.getFullName() != null) {
            admin.setFullName(request.getFullName());
        }

        if (request.getDesignation() != null) {
            admin.setDesignation(request.getDesignation());
        }

        if (request.getMobile() != null) {
            admin.setMobile(request.getMobile());
        }

        if (request.getProfileImage() != null) {
            admin.setProfileImage(request.getProfileImage());
        }

        if (request.getActive() != null) {
            admin.setActive(request.getActive());
        }
    }

    Admin saved = adminRepository.save(admin);
    System.out.println("This is last");

    return mapToResponse(saved);
}

  @Override
public StudentResponse approveStudent(Long studentId) {

    Student student = studentRepository.findById(studentId)
            .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

    student.getUser().setStatus(true);

    Student updatedStudent = studentRepository.save(student);

    return mapper.getRes(updatedStudent);
}

    private AdminResponse mapToResponse(Admin admin) {

        return AdminResponse.builder()
                .adminId(admin.getAdminId())
                .userId(admin.getUser().getId())
                .email(admin.getUser().getEmail())
                .fullName(admin.getFullName())
                .designation(admin.getDesignation())
                .mobile(admin.getMobile())
                .active(admin.getActive())
                .build();
    }
}