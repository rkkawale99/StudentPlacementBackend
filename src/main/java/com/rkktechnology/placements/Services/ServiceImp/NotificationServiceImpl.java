package com.rkktechnology.placements.Services.ServiceImp;

import java.util.List;
import java.util.stream.Collectors;


import org.springframework.stereotype.Service;

import com.rkktechnology.placements.Entity.Notification;
import com.rkktechnology.placements.Entity.User;
import com.rkktechnology.placements.Mapper.NotificationMapper;
import com.rkktechnology.placements.Repository.NotificationRepository;
import com.rkktechnology.placements.Repository.UserRepository;
import com.rkktechnology.placements.ResObj.NotificationResponse;
import com.rkktechnology.placements.Services.NotificationService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;
    private final NotificationMapper mapper;

    @Override
    public void sendNotification(Notification request) {

        User user = userRepository.findById(request.getUser().getId())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        request.setUser(user);
        request.setIsRead(false);

        notificationRepository.save(request);
    }

    @Override
    public List<NotificationResponse> getNotifications(Long userId) {
    	
    	  User user = userRepository.findById(userId)
                  .orElseThrow(() -> new EntityNotFoundException("User not found"));
        return notificationRepository.findByUserIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(notification -> mapper.getRes(notification))
                .collect(Collectors.toList());
    }

    @Override
    public void markAsRead(Long notificationId) {

        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new EntityNotFoundException("Notification not found"));

        notification.setIsRead(true);

        notificationRepository.save(notification);
    }
}