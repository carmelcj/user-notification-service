package com.stackly.user_notification.dto.request;

import com.stackly.user_notification.enums.NotificationType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Request payload for sending a notification to a user")
public class SendNotificationRequest {

    @NotNull(message = "User ID is required")
    @Schema(description = "ID of the target user", example = "1")
    private Long userId;

    @NotNull(message = "Notification type is required")
    @Schema(description = "Channel through which the notification will be sent", example = "EMAIL")
    private NotificationType notificationType;

    @NotBlank(message = "Message is required")
    @Schema(description = "Content of the notification message", example = "Your order #12345 has been shipped!")
    private String message;
}