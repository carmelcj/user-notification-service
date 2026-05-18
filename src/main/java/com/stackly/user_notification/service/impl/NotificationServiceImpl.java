package com.stackly.user_notification.service.impl;

import com.stackly.user_notification.dto.request.SendNotificationRequest;
import com.stackly.user_notification.dto.response.NotificationResponse;
import com.stackly.user_notification.entity.NotificationHistory;
import com.stackly.user_notification.entity.NotificationPreference;
import com.stackly.user_notification.entity.User;
import com.stackly.user_notification.enums.NotificationStatus;
import com.stackly.user_notification.enums.NotificationType;
import com.stackly.user_notification.exception.UserNotFoundException;
import com.stackly.user_notification.mapper.NotificationMapper;
import com.stackly.user_notification.repository.NotificationHistoryRepository;
import com.stackly.user_notification.repository.NotificationPreferenceRepository;
import com.stackly.user_notification.repository.UserRepository;
import com.stackly.user_notification.service.NotificationService;
import com.stackly.user_notification.util.AppConstants;
import com.stackly.user_notification.util.NotificationUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationServiceImpl implements NotificationService {

    private final UserRepository userRepository;
    private final NotificationPreferenceRepository preferenceRepository;
    private final NotificationHistoryRepository historyRepository;
    private final NotificationMapper notificationMapper;

    @Override
    @Transactional
    public NotificationResponse sendNotification(SendNotificationRequest request) {
        log.info("Processing notification for user {} via {}", request.getUserId(), request.getNotificationType());

        // 1. Validate user exists
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new UserNotFoundException(request.getUserId()));

        // 2. Load preferences for this user
        List<NotificationPreference> preferences = preferenceRepository.findByUser(user);

        // 3. Check if the target channel is enabled
        boolean channelEnabled = NotificationUtil.isChannelEnabled(
                user, request.getNotificationType(), preferences);

        NotificationHistory history;

        if (!channelEnabled) {
            log.warn("Channel {} is disabled for user {}", request.getNotificationType(), user.getId());
            history = NotificationUtil.buildFailedRecord(
                    user,
                    request.getNotificationType(),
                    request.getMessage(),
                    AppConstants.CHANNEL_DISABLED
            );
        } else {
            // 4. Simulate dispatch
            String recipient = resolveRecipient(user, request.getNotificationType());
            boolean sent = NotificationUtil.simulateSend(
                    request.getNotificationType(), recipient, request.getMessage());

            if (sent) {
                history = NotificationUtil.buildSentRecord(
                        user, request.getNotificationType(), request.getMessage());
            } else {
                history = NotificationUtil.buildFailedRecord(
                        user, request.getNotificationType(), request.getMessage(), "Dispatch failed");
            }
        }

        // 5. Persist the attempt
        NotificationHistory saved = historyRepository.save(history);
        log.info("Notification recorded: ID={}, status={}", saved.getId(), saved.getStatus());

        return notificationMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationResponse> getNotificationsByUserId(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));
        return historyRepository.findByUser(user)
                .stream()
                .map(notificationMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationResponse> getNotificationsByUserIdAndStatus(Long userId, NotificationStatus status) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));
        return historyRepository.findByUserAndStatus(user, status)
                .stream()
                .map(notificationMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationResponse> getNotificationsByUserIdAndType(Long userId, NotificationType type) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));
        return historyRepository.findByUserAndNotificationType(user, type)
                .stream()
                .map(notificationMapper::toResponse)
                .collect(Collectors.toList());
    }

    // ── Helpers ─────────────────────────────────────────────────────────────

    private String resolveRecipient(User user, NotificationType type) {
        return switch (type) {
            case EMAIL -> user.getEmail();
            case SMS   -> user.getPhone();
            case PUSH  -> "device_token:" + user.getId(); // placeholder for real token
        };
    }
}