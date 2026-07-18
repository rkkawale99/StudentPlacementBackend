package com.rkktechnology.placements.Mapper;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.rkktechnology.placements.Entity.User;
import com.rkktechnology.placements.ResObj.UserResponse;

@Component
public class UserMapper {
	ModelMapper mapper;
	
	public UserMapper(ModelMapper mapper) {
		this.mapper = mapper;
	}
	
    public UserResponse getRes(User s) {
    	return mapper.map(s, UserResponse.class);
    }
    public User getUser(UserResponse s) {
    	return mapper.map(s, User.class);
    }
    
}
