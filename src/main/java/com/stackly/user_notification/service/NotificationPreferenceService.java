package com.stackly.user_notification.service;

import com.stackly.user_notification.dto.request.UpdatePreferenceRequest;
import com.stackly.user_notification.dto.response.NotificationPreferenceResponse;

import java.util.List;

public interface NotificationPreferenceService {

    NotificationPreferenceResponse updatePreference(Long userId, UpdatePreferenceRequest request);

    List<NotificationPreferenceResponse> getPreferencesByUserId(Long userId);
}