package com.rkktechnology.placements.Services;

import java.util.List;

import com.rkktechnology.placements.Entity.Skill;
import com.rkktechnology.placements.ResObj.SkillResponse;

public interface SkillService {

    SkillResponse addSkill(Skill request);

    List<SkillResponse> getAllSkills();
    
    SkillResponse getSkillById(Long id);

    SkillResponse updateSkill(Long id, Skill request);

    void deleteSkill(Long id);
}
