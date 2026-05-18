package com.stackly.user_notification.util;

import com.stackly.user_notification.entity.NotificationHistory;
import com.stackly.user_notification.entity.NotificationPreference;
import com.stackly.user_notification.entity.User;
import com.stackly.user_notification.enums.NotificationStatus;
import com.stackly.user_notification.enums.NotificationType;
import lombok.extern.slf4j.Slf4j;

import java.util.Optional;

@Slf4j
public final class NotificationUtil {

    private NotificationUtil() {}

    /**
     * Checks whether the given channel type is enabled for the user
     * in the provided list of preferences.
     */
    public static boolean isChannelEnabled(User user,
                                           NotificationType type,
                                           java.util.List<NotificationPreference> preferences) {
        return preferences.stream()
                .filter(p -> p.getNotificationType() == type)
                .findFirst()
                .map(NotificationPreference::isEnabled)
                .orElse(false);
    }

    /**
     * Simulates the actual dispatch of a notification.
     * In a real system this would delegate to an SMTP / SMS / FCM gateway.
     * Returns true when the simulated send succeeds.
     */
    public static boolean simulateSend(NotificationType type, String recipient, String message) {
        log.info("[SIMULATE] Sending {} notification to '{}': {}", type, recipient, message);
        // Always succeeds in simulation
        return true;
    }

    /**
     * Builds a NotificationHistory record with SENT status.
     */
    public static NotificationHistory buildSentRecord(User user,
                                                      NotificationType type,
                                                      String message) {
        return NotificationHistory.builder()
                .user(user)
                .notificationType(type)
                .message(message)
                .status(NotificationStatus.SENT)
                .build();
    }

    /**
     * Builds a NotificationHistory record with FAILED status.
     */
    public static NotificationHistory buildFailedRecord(User user,
                                                        NotificationType type,
                                                        String message,
                                                        String reason) {
        return NotificationHistory.builder()
                .user(user)
                .notificationType(type)
                .message(message)
                .status(NotificationStatus.FAILED)
                .failureReason(reason)
                .build();
    }
}