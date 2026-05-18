package com.stackly.user_notification.service.impl;

import com.stackly.user_notification.dto.request.UpdatePreferenceRequest;
import com.stackly.user_notification.dto.response.NotificationPreferenceResponse;
import com.stackly.user_notification.entity.NotificationPreference;
import com.stackly.user_notification.entity.User;
import com.stackly.user_notification.exception.PreferenceNotFoundException;
import com.stackly.user_notification.exception.UserNotFoundException;
import com.stackly.user_notification.mapper.NotificationPreferenceMapper;
import com.stackly.user_notification.repository.NotificationPreferenceRepository;
import com.stackly.user_notification.repository.UserRepository;
import com.stackly.user_notification.service.NotificationPreferenceService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationPreferenceServiceImpl implements NotificationPreferenceService {

    private final UserRepository userRepository;
    private final NotificationPreferenceRepository preferenceRepository;
    private final NotificationPreferenceMapper preferenceMapper;

    @Override
    @Transactional
    public NotificationPreferenceResponse updatePreference(Long userId, UpdatePreferenceRequest request) {
        log.info("Updating preference for user {} - type: {}, enabled: {}",
                userId, request.getNotificationType(), request.getEnabled());

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        NotificationPreference preference = preferenceRepository
                .findByUserAndNotificationType(user, request.getNotificationType())
                .orElseThrow(() -> new PreferenceNotFoundException(
                        "Preference not found for type: " + request.getNotificationType()));

        preference.setEnabled(request.getEnabled());
        NotificationPreference saved = preferenceRepository.save(preference);

        log.info("Preference updated: ID={}, enabled={}", saved.getId(), saved.isEnabled());
        return preferenceMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationPreferenceResponse> getPreferencesByUserId(Long userId) {
        log.info("Fetching preferences for user ID: {}", userId);

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        return preferenceRepository.findByUser(user)
                .stream()
                .map(preferenceMapper::toResponse)
                .collect(Collectors.toList());
    }
}