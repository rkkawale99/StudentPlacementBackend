
package com.rkktechnology.placements.Mapper;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.rkktechnology.placements.Entity.Notification;
import com.rkktechnology.placements.ResObj.NotificationResponse;

@Component
public class NotificationMapper {
	ModelMapper mapper;

	public NotificationMapper(ModelMapper mapper) {
		this.mapper = mapper;
	}

	public NotificationResponse getRes(Notification s) {
		return mapper.map(s, NotificationResponse.class);
	}

	public Notification getNotification(NotificationResponse s) {
		return mapper.map(s, Notification.class);
	}
}
