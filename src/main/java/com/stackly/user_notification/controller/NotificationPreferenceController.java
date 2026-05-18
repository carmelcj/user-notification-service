package com.stackly.user_notification.controller;

import com.stackly.user_notification.dto.request.UpdatePreferenceRequest;
import com.stackly.user_notification.dto.response.ApiResponse;
import com.stackly.user_notification.dto.response.NotificationPreferenceResponse;
import com.stackly.user_notification.service.NotificationPreferenceService;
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
@RequestMapping(AppConstants.PREFS_PATH)
@RequiredArgsConstructor
@Tag(name = "Notification Preferences",
        description = "APIs for managing per-user notification channel preferences")
public class NotificationPreferenceController {

    private final NotificationPreferenceService preferenceService;

    @PutMapping("/users/{userId}")
    @Operation(summary = "Update notification preference",
            description = "Enable or disable a specific notification channel for a user")
    public ResponseEntity<ApiResponse<NotificationPreferenceResponse>> updatePreference(
            @Parameter(description = "User ID", required = true) @PathVariable Long userId,
            @Valid @RequestBody UpdatePreferenceRequest request) {

        NotificationPreferenceResponse response = preferenceService.updatePreference(userId, request);
        return ResponseEntity.ok(ApiResponse.success(AppConstants.PREFERENCE_UPDATED, response));
    }

    @GetMapping("/users/{userId}")
    @Operation(summary = "Get all preferences for a user",
            description = "Returns preferences for all three channels (EMAIL, SMS, PUSH)")
    public ResponseEntity<ApiResponse<List<NotificationPreferenceResponse>>> getPreferences(
            @Parameter(description = "User ID", required = true) @PathVariable Long userId) {

        List<NotificationPreferenceResponse> preferences =
                preferenceService.getPreferencesByUserId(userId);
        return ResponseEntity.ok(ApiResponse.success(AppConstants.PREFERENCES_FETCHED, preferences));
    }
}