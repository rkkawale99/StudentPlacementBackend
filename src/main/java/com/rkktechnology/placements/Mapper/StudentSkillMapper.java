package com.rkktechnology.placements.Mapper;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.rkktechnology.placements.Entity.StudentSkill;
import com.rkktechnology.placements.ResObj.StudentSkillResponse;

@Component
public class StudentSkillMapper {

	ModelMapper mapper;

	public StudentSkillMapper(ModelMapper mapper) {
		this.mapper = mapper;
	}

	public StudentSkillResponse getRes(StudentSkill s) {
		return mapper.map(s, StudentSkillResponse.class);
	}

	public StudentSkill getStudentSkill(StudentSkillResponse s) {
		return mapper.map(s, StudentSkill.class);
	}
}