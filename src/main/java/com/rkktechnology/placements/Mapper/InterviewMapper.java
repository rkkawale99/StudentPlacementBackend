
package com.rkktechnology.placements.Mapper;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.rkktechnology.placements.Entity.Interviews;
import com.rkktechnology.placements.ResObj.InterviewResponse;

@Component
public class InterviewMapper {

ModelMapper mapper;
	
	public InterviewMapper(ModelMapper mapper) {
		this.mapper = mapper;
	}
	
    public InterviewResponse getRes(Interviews s) {
		if(s == null )return null;
		InterviewResponse res = mapper.map(s, InterviewResponse.class);
		if(s.getApplication() != null && s.getApplication().getJob() != null){
			res.setJobRole(s.getApplication().getJob().getJobRole());
			res.setAppStatus(s.getApplication().getStatus());
			res.setFullName(s.getApplication().getStudent().getFirstName() + " " + s.getApplication().getStudent().getLastName());
		}
		return res;
    	 
    }
    public Interviews getInterviews(InterviewResponse s) {
    	return mapper.map(s, Interviews.class);
    }
}
