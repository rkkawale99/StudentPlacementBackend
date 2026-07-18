
package com.rkktechnology.placements.Mapper;


import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.rkktechnology.placements.Entity.Company;
import com.rkktechnology.placements.ResObj.CompanyResponse;
@Component
public class CompanyMapper {

ModelMapper mapper;
	
	public CompanyMapper(ModelMapper mapper) {
		this.mapper = mapper;
	}
	
    public CompanyResponse getRes(Company s) {
    	return mapper.map(s, CompanyResponse.class);
    }
    public Company getCompany(CompanyResponse s) {
    	return mapper.map(s, Company.class);
    }
}
