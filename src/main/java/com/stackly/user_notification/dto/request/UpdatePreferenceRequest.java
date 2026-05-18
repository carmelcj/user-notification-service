package com.stackly.user_notification.dto.request;

import com.stackly.user_notification.enums.NotificationType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Request payload for updating a notification preference")
public class UpdatePreferenceRequest {

    @NotNull(message = "Notification type is required")
    @Schema(description = "Type of notification channel", example = "EMAIL")
    private NotificationType notificationType;

    @NotNull(message = "Enabled flag is required")
    @Schema(description = "Whether this channel is enabled for the user", example = "true")
    private Boolean enabled;
}