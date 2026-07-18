package com.rkktechnology.placements.Services;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.rkktechnology.placements.Entity.Student;
import com.rkktechnology.placements.ResObj.DashboardStudent;
import com.rkktechnology.placements.ResObj.StudentResponse;

public interface StudentService {

    StudentResponse updateStudent(Student request);

    StudentResponse getStudentById(Long id);

    List<StudentResponse> getAllStudents();

    void deleteStudent(Long id);
    
    StudentResponse getStudent();

     public Student savephoto(MultipartFile photo)
            throws IOException;

    DashboardStudent getDashboard();

    List<StudentResponse> searchStudents(String keyword);
}
