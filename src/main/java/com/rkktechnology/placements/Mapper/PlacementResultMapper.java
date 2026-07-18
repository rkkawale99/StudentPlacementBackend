
package com.rkktechnology.placements.Mapper;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.rkktechnology.placements.Entity.PlacementResult;
import com.rkktechnology.placements.ResObj.PlacementResultResponse;

@Component
public class PlacementResultMapper {
	ModelMapper mapper;
	ApplicationMapper applicationMapper;
	JobMapper jobMapper;

	public PlacementResultMapper(ModelMapper mapper, ApplicationMapper applicationMapper, JobMapper jobMapper) {
		this.mapper = mapper;
		this.applicationMapper = applicationMapper;
		this.jobMapper = jobMapper;
	}

	public PlacementResultResponse getRes(PlacementResult s) {
		PlacementResultResponse res = mapper.map(s, PlacementResultResponse.class);
		
		if(s.getJob() != null && s.getApplication() != null){
			res.setCompanyName(s.getJob().getCompany().getCompanyName());
			res.setSalary(s.getJob().getSalaryPackage());
			res.setJobRole(s.getJob().getJobRole());
			res.setStudentName(s.getApplication().getStudent().getFirstName() + " " + s.getApplication().getStudent().getLastName() );
		}
		return res;
	}

	public PlacementResult getPlacementResult(PlacementResultResponse s) {
		return mapper.map(s, PlacementResult.class);
	}
}
