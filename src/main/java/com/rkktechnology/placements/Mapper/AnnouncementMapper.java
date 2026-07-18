
package com.rkktechnology.placements.Mapper;


import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.rkktechnology.placements.Entity.Announcement;
import com.rkktechnology.placements.ResObj.AnnouncementResponse;

@Component
public class AnnouncementMapper {
	ModelMapper mapper;
	
	public AnnouncementMapper(ModelMapper mapper) {
		this.mapper = mapper;
	}
	
    public AnnouncementResponse getRes(Announcement s) {
    	return mapper.map(s, AnnouncementResponse.class);
    }
    public Announcement getAnnouncement(AnnouncementResponse s) {
    	return mapper.map(s, Announcement.class);
    }
    
}
