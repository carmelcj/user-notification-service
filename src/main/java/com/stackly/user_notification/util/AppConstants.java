package com.stackly.user_notification.util;

public final class AppConstants {

    private AppConstants() {}

    // API base paths
    public static final String API_BASE      = "/api/v1";
    public static final String USERS_PATH    = API_BASE + "/users";
    public static final String PREFS_PATH    = API_BASE + "/preferences";
    public static final String NOTIF_PATH    = API_BASE + "/notifications";

    // Success messages
    public static final String USER_CREATED            = "User created successfully";
    public static final String USER_FETCHED            = "User fetched successfully";
    public static final String USERS_FETCHED           = "All users fetched successfully";
    public static final String PREFERENCE_UPDATED      = "Preference updated successfully";
    public static final String PREFERENCES_FETCHED     = "Preferences fetched successfully";
    public static final String NOTIFICATION_SENT       = "Notification processed successfully";
    public static final String NOTIFICATIONS_FETCHED   = "Notifications fetched successfully";

    // Failure messages
    public static final String CHANNEL_DISABLED        = "Notification channel is disabled for this user";
    public static final String USER_EMAIL_EXISTS       = "A user with this email already exists";
}