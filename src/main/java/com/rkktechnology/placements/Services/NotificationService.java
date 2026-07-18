package com.rkktechnology.placements.Services;

import java.util.List;

import com.rkktechnology.placements.Entity.Notification;
import com.rkktechnology.placements.ResObj.NotificationResponse;

public interface NotificationService {

    void sendNotification(Notification request);

    List<NotificationResponse> getNotifications(Long userId);

    void markAsRead(Long notificationId);
}
