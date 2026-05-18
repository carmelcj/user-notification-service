package com.stackly.user_notification.exception;

public class PreferenceNotFoundException extends RuntimeException {

    public PreferenceNotFoundException(String message) {
        super(message);
    }
}