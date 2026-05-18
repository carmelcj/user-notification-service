package com.stackly.user_notification.service;

import com.stackly.user_notification.dto.request.CreateUserRequest;
import com.stackly.user_notification.dto.response.UserResponse;

import java.util.List;

public interface UserService {

    UserResponse createUser(CreateUserRequest request);

    UserResponse getUserById(Long id);

    List<UserResponse> getAllUsers();
}