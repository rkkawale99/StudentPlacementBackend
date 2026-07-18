package com.rkktechnology.placements.Controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.rkktechnology.placements.Entity.Skill;
import com.rkktechnology.placements.ResObj.SkillResponse;
import com.rkktechnology.placements.Response.SuccessResponse;
import com.rkktechnology.placements.Services.SkillService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/skills")
@RequiredArgsConstructor
public class SkillController {

    private final SkillService skillService;

    @GetMapping
    public ResponseEntity<SuccessResponse<List<SkillResponse>>> getAll() {

        List<SkillResponse> skills = skillService.getAllSkills();

        SuccessResponse<List<SkillResponse>> res = SuccessResponse
                .<List<SkillResponse>>builder()
                .status(HttpStatus.OK.value())
                .message("Skills fetched successfully")
                .data(skills)
                .build();

        return ResponseEntity.ok(res);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SuccessResponse<SkillResponse>> getById(@PathVariable Long id) {

        SkillResponse skill = skillService.getSkillById(id);

        SuccessResponse<SkillResponse> res = SuccessResponse
                .<SkillResponse>builder()
                .status(HttpStatus.OK.value())
                .message("Skill fetched successfully")
                .data(skill)
                .build();

        return ResponseEntity.ok(res);
    }

    @PostMapping("/create")
    public ResponseEntity<SuccessResponse<SkillResponse>> create(@RequestBody Skill request) {

        SkillResponse skill = skillService.addSkill(request);

        SuccessResponse<SkillResponse> res = SuccessResponse
                .<SkillResponse>builder()
                .status(HttpStatus.CREATED.value())
                .message("Skill added successfully")
                .data(skill)
                .build();

        return new ResponseEntity<>(res, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SuccessResponse<SkillResponse>> update(
            @PathVariable Long id,
            @RequestBody Skill request) {

        SkillResponse skill = skillService.updateSkill(id, request);

        SuccessResponse<SkillResponse> res = SuccessResponse
                .<SkillResponse>builder()
                .status(HttpStatus.OK.value())
                .message("Skill updated successfully")
                .data(skill)
                .build();

        return ResponseEntity.ok(res);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<SuccessResponse<String>> delete(@PathVariable Long id) {

        skillService.deleteSkill(id);

        SuccessResponse<String> res = SuccessResponse
                .<String>builder()
                .status(HttpStatus.OK.value())
                .message("Skill deleted successfully")
                .data("Deleted Successfully")
                .build();

        return ResponseEntity.ok(res);
    }
}