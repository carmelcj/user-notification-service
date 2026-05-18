package com.stackly.user_notification.service;

import com.stackly.user_notification.dto.request.SendNotificationRequest;
import com.stackly.user_notification.dto.response.NotificationResponse;
import com.stackly.user_notification.enums.NotificationStatus;
import com.stackly.user_notification.enums.NotificationType;

import java.util.List;

public interface NotificationService {

    NotificationResponse sendNotification(SendNotificationRequest request);

    List<NotificationResponse> getNotificationsByUserId(Long userId);

    List<NotificationResponse> getNotificationsByUserIdAndStatus(Long userId, NotificationStatus status);

    List<NotificationResponse> getNotificationsByUserIdAndType(Long userId, NotificationType type);
}