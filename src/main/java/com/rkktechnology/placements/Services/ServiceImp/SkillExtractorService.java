package com.rkktechnology.placements.Services.ServiceImp;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.rkktechnology.placements.Entity.Skill;
import com.rkktechnology.placements.Repository.SkillRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SkillExtractorService {

    private final SkillRepository skillRepository;

    public Set<String> extractSkills(String description){

        if(description==null || description.isBlank())
            return Collections.emptySet();

        String text = normalize(description);

        Set<String> skills = new HashSet<>();

        List<Skill> allSkills = skillRepository.findAll();

        for(Skill skill : allSkills){

            String skillName = normalize(skill.getSkillName());

            if(text.contains(skillName)){
                skills.add(skill.getSkillName());
            }
        }

        return skills;
    }

    private String normalize(String text){

        text = text.toLowerCase();

        text = text.replace("reactjs","react");
        text = text.replace("react.js","react");

        text = text.replace("node.js","nodejs");
        text = text.replace("node js","nodejs");

        text = text.replace("spring boot","springboot");
        text = text.replace("spring-boot","springboot");

        text = text.replace("postgresql","postgres");

        text = text.replace("javascript","js");

        text = text.replaceAll("[^a-z0-9+# ]"," ");

        text = text.replaceAll("\\s+"," ");

        return text.trim();
    }
}
