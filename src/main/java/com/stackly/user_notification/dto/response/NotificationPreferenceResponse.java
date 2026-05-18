package com.stackly.user_notification.dto.response;

import com.stackly.user_notification.enums.NotificationType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Notification preference details response")
public class NotificationPreferenceResponse {

    @Schema(description = "Preference record ID", example = "1")
    private Long id;

    @Schema(description = "ID of the associated user", example = "1")
    private Long userId;

    @Schema(description = "Notification channel type", example = "EMAIL")
    private NotificationType notificationType;

    @Schema(description = "Whether the channel is enabled", example = "true")
    private boolean enabled;

    @Schema(description = "Record creation timestamp")
    private LocalDateTime createdAt;

    @Schema(description = "Last update timestamp")
    private LocalDateTime updatedAt;
}