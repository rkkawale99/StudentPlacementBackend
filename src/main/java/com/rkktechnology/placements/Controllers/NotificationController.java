package com.rkktechnology.placements.Controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.rkktechnology.placements.Entity.Notification;
import com.rkktechnology.placements.ResObj.NotificationResponse;
import com.rkktechnology.placements.Response.SuccessResponse;
import com.rkktechnology.placements.Services.NotificationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    // Send Notification
    @PostMapping
    public ResponseEntity<SuccessResponse<String>> sendNotification(
            @RequestBody Notification request) {

        notificationService.sendNotification(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        SuccessResponse.<String>builder()
                                .status(HttpStatus.CREATED.value())
                                .message("Notification sent successfully")
                                .data("Notification sent successfully")
                                .build()
                );
    }

    // Get User Notifications
    @GetMapping("/user/{userId}")
    public ResponseEntity<SuccessResponse<List<NotificationResponse>>> getNotifications(
            @PathVariable Long userId) {

        List<NotificationResponse> notifications =
                notificationService.getNotifications(userId);

        return ResponseEntity.ok(
                SuccessResponse.<List<NotificationResponse>>builder()
                        .status(HttpStatus.OK.value())
                        .message("Notifications fetched successfully")
                        .data(notifications)
                        .build()
        );
    }

    // Mark Notification as Read
    @PutMapping("/{notificationId}/read")
    public ResponseEntity<SuccessResponse<String>> markAsRead(
            @PathVariable Long notificationId) {

        notificationService.markAsRead(notificationId);

        return ResponseEntity.ok(
                SuccessResponse.<String>builder()
                        .status(HttpStatus.OK.value())
                        .message("Notification marked as read")
                        .data("Notification marked as read")
                        .build()
        );
    }
}