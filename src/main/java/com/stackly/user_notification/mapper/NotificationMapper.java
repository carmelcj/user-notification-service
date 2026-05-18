package com.stackly.user_notification.mapper;

import com.stackly.user_notification.dto.response.NotificationResponse;
import com.stackly.user_notification.entity.NotificationHistory;
import org.springframework.stereotype.Component;

@Component
public class NotificationMapper {

    public NotificationResponse toResponse(NotificationHistory history) {
        return NotificationResponse.builder()
                .id(history.getId())
                .userId(history.getUser().getId())
                .notificationType(history.getNotificationType())
                .message(history.getMessage())
                .status(history.getStatus())
                .failureReason(history.getFailureReason())
                .sentAt(history.getSentAt())
                .build();
    }
}