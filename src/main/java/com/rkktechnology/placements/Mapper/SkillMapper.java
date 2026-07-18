
package com.rkktechnology.placements.Mapper;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.rkktechnology.placements.Entity.Skill;
import com.rkktechnology.placements.ResObj.SkillResponse;

@Component
public class SkillMapper {
	ModelMapper mapper;

	public SkillMapper(ModelMapper mapper) {
		this.mapper = mapper;
	}

	public SkillResponse getRes(Skill s) {
		return mapper.map(s, SkillResponse.class);
	}

	public Skill getSkill(SkillResponse s) {
		return mapper.map(s, Skill.class);
	}
}
