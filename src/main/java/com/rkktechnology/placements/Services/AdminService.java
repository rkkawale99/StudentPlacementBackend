package com.rkktechnology.placements.Services;


import com.rkktechnology.placements.Entity.Admin;
import com.rkktechnology.placements.ResObj.AdminResponse;
import com.rkktechnology.placements.ResObj.StudentResponse;

public interface AdminService {

    // Create admin profile
	 AdminResponse updateAdmin(Admin request);

    // Approve student profile
    StudentResponse approveStudent(Long studentId);
}