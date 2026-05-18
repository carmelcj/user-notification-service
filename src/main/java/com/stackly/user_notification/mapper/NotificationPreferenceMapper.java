package com.stackly.user_notification.mapper;

import com.stackly.user_notification.dto.response.NotificationPreferenceResponse;
import com.stackly.user_notification.entity.NotificationPreference;
import org.springframework.stereotype.Component;

@Component
public class NotificationPreferenceMapper {

    public NotificationPreferenceResponse toResponse(NotificationPreference preference) {
        return NotificationPreferenceResponse.builder()
                .id(preference.getId())
                .userId(preference.getUser().getId())
                .notificationType(preference.getNotificationType())
                .enabled(preference.isEnabled())
                .createdAt(preference.getCreatedAt())
                .updatedAt(preference.getUpdatedAt())
                .build();
    }
}