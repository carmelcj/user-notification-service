package com.stackly.user_notification.dto.response;

import com.stackly.user_notification.enums.NotificationStatus;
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
@Schema(description = "Notification history record response")
public class NotificationResponse {

    @Schema(description = "Notification history record ID", example = "1")
    private Long id;

    @Schema(description = "ID of the target user", example = "1")
    private Long userId;

    @Schema(description = "Channel used for the notification", example = "EMAIL")
    private NotificationType notificationType;

    @Schema(description = "Message content", example = "Your order has been shipped!")
    private String message;

    @Schema(description = "Delivery status", example = "SENT")
    private NotificationStatus status;

    @Schema(description = "Reason for failure (if status is FAILED)", example = "Channel disabled")
    private String failureReason;

    @Schema(description = "Timestamp when the notification was attempted")
    private LocalDateTime sentAt;
}