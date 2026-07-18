
package com.rkktechnology.placements.Mapper;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.rkktechnology.placements.Entity.Student;
import com.rkktechnology.placements.ResObj.StudentResponse;
@Component
public class StudentMapper {
	ModelMapper mapper;

	public StudentMapper(ModelMapper mapper) {
		this.mapper = mapper;
	}

	public StudentResponse getRes(Student s) {
		return mapper.map(s, StudentResponse.class);
	}

	public Student getStudent(StudentResponse s) {
		return mapper.map(s, Student.class);
	}
}
