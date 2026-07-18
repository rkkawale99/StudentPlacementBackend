package com.rkktechnology.placements.Services;

import java.util.List;

import com.rkktechnology.placements.ResObj.StudentSkillResponse;

public interface StudentSkillService {

    StudentSkillResponse assignSkill(String name);

    void removeSkill(Long skillId);

    List<StudentSkillResponse> getStudentSkills(Long studentId);
}
