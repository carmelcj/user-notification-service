package com.stackly.user_notification.controller;

import com.stackly.user_notification.dto.request.SendNotificationRequest;
import com.stackly.user_notification.dto.response.ApiResponse;
import com.stackly.user_notification.dto.response.NotificationResponse;
import com.stackly.user_notification.enums.NotificationStatus;
import com.stackly.user_notification.enums.NotificationType;
import com.stackly.user_notification.service.NotificationService;
import com.stackly.user_notification.util.AppConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(AppConstants.NOTIF_PATH)
@RequiredArgsConstructor
@Tag(name = "Notification Delivery",
        description = "APIs for sending notifications and querying notification history")
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping("/send")
    @Operation(summary = "Send a notification",
            description = "Sends a notification to a user via the specified channel. "
                    + "Records FAILED if the channel is disabled.")
    public ResponseEntity<ApiResponse<NotificationResponse>> sendNotification(
            @Valid @RequestBody SendNotificationRequest request) {

        NotificationResponse response = notificationService.sendNotification(request);
        return ResponseEntity.ok(ApiResponse.success(AppConstants.NOTIFICATION_SENT, response));
    }

    @GetMapping("/users/{userId}")
    @Operation(summary = "Get all notifications for a user")
    public ResponseEntity<ApiResponse<List<NotificationResponse>>> getNotificationsByUser(
            @Parameter(description = "User ID", required = true) @PathVariable Long userId) {

        List<NotificationResponse> notifications = notificationService.getNotificationsByUserId(userId);
        return ResponseEntity.ok(ApiResponse.success(AppConstants.NOTIFICATIONS_FETCHED, notifications));
    }

    @GetMapping("/users/{userId}/status/{status}")
    @Operation(summary = "Get notifications by status for a user")
    public ResponseEntity<ApiResponse<List<NotificationResponse>>> getByStatus(
            @Parameter(description = "User ID", required = true) @PathVariable Long userId,
            @Parameter(description = "SENT or FAILED", required = true)
            @PathVariable NotificationStatus status) {

        List<NotificationResponse> notifications =
                notificationService.getNotificationsByUserIdAndStatus(userId, status);
        return ResponseEntity.ok(ApiResponse.success(AppConstants.NOTIFICATIONS_FETCHED, notifications));
    }

    @GetMapping("/users/{userId}/type/{type}")
    @Operation(summary = "Get notifications by type for a user")
    public ResponseEntity<ApiResponse<List<NotificationResponse>>> getByType(
            @Parameter(description = "User ID", required = true) @PathVariable Long userId,
            @Parameter(description = "EMAIL, SMS or PUSH", required = true)
            @PathVariable NotificationType type) {

        List<NotificationResponse> notifications =
                notificationService.getNotificationsByUserIdAndType(userId, type);
        return ResponseEntity.ok(ApiResponse.success(AppConstants.NOTIFICATIONS_FETCHED, notifications));
    }
}