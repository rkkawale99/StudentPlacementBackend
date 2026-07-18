package com.rkktechnology.placements.Controllers;

import java.io.IOException;
import java.util.List;


import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.rkktechnology.placements.Entity.Student;
import com.rkktechnology.placements.ResObj.DashboardStudent;
import com.rkktechnology.placements.ResObj.StudentResponse;
import com.rkktechnology.placements.Response.SuccessResponse;
import com.rkktechnology.placements.Services.StudentService;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "http://localhost:5173")
public class StudentController {

    private final StudentService service;

    StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<SuccessResponse<List<StudentResponse>>> getAll() {

        List<StudentResponse> students = service.getAllStudents();

        return ResponseEntity.ok(
                SuccessResponse.<List<StudentResponse>>builder()
                        .status(HttpStatus.OK.value())
                        .message("Students fetched successfully")
                        .data(students)
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<SuccessResponse<StudentResponse>> getById(@PathVariable Long id) {

        StudentResponse student = service.getStudentById(id);

        return ResponseEntity.ok(
                SuccessResponse.<StudentResponse>builder()
                        .status(HttpStatus.OK.value())
                        .message("Student fetched successfully")
                        .data(student)
                        .build()
        );
    }

 @GetMapping("/dashboard")
    public ResponseEntity<SuccessResponse<DashboardStudent>> getDashboard() {

        DashboardStudent student = service.getDashboard();

        return ResponseEntity.ok(
                SuccessResponse.<DashboardStudent>builder()
                        .status(HttpStatus.OK.value())
                        .message("Student Dashboard successfully")
                        .data(student)
                        .build()
        );
    }

    @GetMapping("/get")
    public ResponseEntity<SuccessResponse<StudentResponse>> getStudent() {

        StudentResponse student = service.getStudent();

        return ResponseEntity.ok(
                SuccessResponse.<StudentResponse>builder()
                        .status(HttpStatus.OK.value())
                        .message("Student fetched successfully")
                        .data(student)
                        .build()
        );
    }
      @GetMapping("/get/photo")
    public ResponseEntity<byte[]> getPhoto() {

        StudentResponse student = service.getStudent();
        MediaType mediaType = MediaType.APPLICATION_OCTET_STREAM;

if (student.getPhotoType() != null && !student.getPhotoType().isBlank()) {
    mediaType = MediaType.parseMediaType(student.getPhotoType());
}

        return ResponseEntity.ok()
                .contentType(mediaType)
                .body(student.getPhoto());
        
    }

//    @PostMapping("/create")
//    public ResponseEntity<SuccessResponse<StudentResponse>> create(@RequestBody Student request) {
//
//        StudentResponse student = service.createStudent(request);
//
//        return ResponseEntity.status(HttpStatus.CREATED)
//                .body(
//                        SuccessResponse.<StudentResponse>builder()
//                                .status(HttpStatus.CREATED.value())
//                                .message("Student created successfully")
//                                .data(student)
//                                .build()
//                );
//    }

    @PostMapping("/create")
    public ResponseEntity<SuccessResponse<StudentResponse>> update(@RequestBody Student request) {
    
    	System.out.println("Step1");
        StudentResponse student = service.updateStudent(request);

        return ResponseEntity.ok(
                SuccessResponse.<StudentResponse>builder()
                        .status(HttpStatus.OK.value())
                        .message("Student updated successfully")
                        .data(student)
                        .build()
        );
    }
    
    @GetMapping("/test")
    public String get() {
		return  "This is Rudhi";
	}


    @PostMapping(value="/upload",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Student> upload(
            @RequestParam MultipartFile photo)

            throws IOException{

        Student student =
                service.savephoto(photo);

        return ResponseEntity.ok(student);
            }

    @DeleteMapping("/{id}")
    public ResponseEntity<SuccessResponse<Void>> delete(@PathVariable Long id) {

        service.deleteStudent(id);

        return ResponseEntity.ok(
                SuccessResponse.<Void>builder()
                        .status(HttpStatus.OK.value())
                        .message("Student deleted successfully")
                        .data(null)
                        .build()
        );
    }
}