package com.rkktechnology.placements.Controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.rkktechnology.placements.ResObj.StudentSkillResponse;
import com.rkktechnology.placements.Response.SuccessResponse;
import com.rkktechnology.placements.Services.StudentSkillService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/student-skills")
@RequiredArgsConstructor
public class StudentSkillController {

    private final StudentSkillService studentSkillService;

    // Assign Skill to Student **********change this assign skill by skill name***************
    @PostMapping("/assign")
    public ResponseEntity<SuccessResponse<StudentSkillResponse>> assignSkill(
            @RequestParam String name) {

        StudentSkillResponse s=studentSkillService.assignSkill(name);

        SuccessResponse<StudentSkillResponse> res = SuccessResponse.<StudentSkillResponse>builder()
                .status(HttpStatus.CREATED.value())
                .message("Skill assigned successfully")
                .data(s)
                .build();

        return new ResponseEntity<>(res, HttpStatus.CREATED);
    }

    // Remove Skill from Student
    @DeleteMapping("/remove/{skillId}")
    public ResponseEntity<SuccessResponse<String>> removeSkill(
            @PathVariable Long skillId) {

        studentSkillService.removeSkill(skillId);

        SuccessResponse<String> res = SuccessResponse.<String>builder()
                .status(HttpStatus.OK.value())
                .message("Skill removed successfully")
                .data("Skill Removed")
                .build();

        return ResponseEntity.ok(res);
    }

    // Get All Skills of Student
    @GetMapping("/student/{studentId}")
    public ResponseEntity<SuccessResponse<List<StudentSkillResponse>>> getStudentSkills(
            @PathVariable Long studentId) {

        List<StudentSkillResponse> skills =
                studentSkillService.getStudentSkills(studentId);

        SuccessResponse<List<StudentSkillResponse>> res =
                SuccessResponse.<List<StudentSkillResponse>>builder()
                        .status(HttpStatus.OK.value())
                        .message("Student skills fetched successfully")
                        .data(skills)
                        .build();

        return ResponseEntity.ok(res);
    }
}