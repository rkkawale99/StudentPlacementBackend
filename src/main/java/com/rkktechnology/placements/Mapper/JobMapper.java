
package com.rkktechnology.placements.Mapper;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.rkktechnology.placements.Entity.Job;

import com.rkktechnology.placements.ResObj.JobResponse;
@Component
public class JobMapper {

	ModelMapper mapper;

	public JobMapper(ModelMapper mapper) {
		this.mapper = mapper;
	}

public JobResponse getRes(Job job) {
    JobResponse res = mapper.map(job, JobResponse.class);
    res.setCompanyName(
        job.getCompany() != null ? job.getCompany().getCompanyName() : null
    );
    return res;
}

	public Job getJob(JobResponse s) {
		return mapper.map(s, Job.class);
	}
}

