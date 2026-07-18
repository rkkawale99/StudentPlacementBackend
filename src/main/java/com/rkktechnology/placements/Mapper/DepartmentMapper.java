
package com.rkktechnology.placements.Mapper;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.rkktechnology.placements.Entity.Department;

import com.rkktechnology.placements.ResObj.DepartmentResponse;
@Component
public class DepartmentMapper {

	ModelMapper mapper;

	public DepartmentMapper(ModelMapper mapper) {
		this.mapper = mapper;
	}

	public DepartmentResponse getRes(Department s) {
		return mapper.map(s, DepartmentResponse.class);
	}

	public Department getDepartment(DepartmentResponse s) {
		return mapper.map(s, Department.class);
	}
}
