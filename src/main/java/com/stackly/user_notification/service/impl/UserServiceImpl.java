package com.stackly.user_notification.service.impl;

import com.stackly.user_notification.dto.request.CreateUserRequest;
import com.stackly.user_notification.dto.response.UserResponse;
import com.stackly.user_notification.entity.NotificationPreference;
import com.stackly.user_notification.entity.User;
import com.stackly.user_notification.enums.NotificationType;
import com.stackly.user_notification.exception.UserNotFoundException;
import com.stackly.user_notification.mapper.UserMapper;
import com.stackly.user_notification.repository.NotificationPreferenceRepository;
import com.stackly.user_notification.repository.UserRepository;
import com.stackly.user_notification.service.UserService;
import com.stackly.user_notification.util.AppConstants;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final NotificationPreferenceRepository preferenceRepository;
    private final UserMapper userMapper;

    @Override
    @Transactional
    public UserResponse createUser(CreateUserRequest request) {
        log.info("Creating user with email: {}", request.getEmail());

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException(AppConstants.USER_EMAIL_EXISTS);
        }

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .build();

        User savedUser = userRepository.save(user);

        // Initialize all channels as DISABLED by default
        List<NotificationPreference> defaultPreferences = Arrays.stream(NotificationType.values())
                .map(type -> NotificationPreference.builder()
                        .user(savedUser)
                        .notificationType(type)
                        .enabled(false)
                        .build())
                .collect(Collectors.toList());

        preferenceRepository.saveAll(defaultPreferences);

        log.info("User created with ID: {}", savedUser.getId());
        return userMapper.toResponse(savedUser);
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse getUserById(Long id) {
        log.info("Fetching user by ID: {}", id);
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        return userMapper.toResponse(user);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {
        log.info("Fetching all users");
        return userRepository.findAll()
                .stream()
                .map(userMapper::toResponse)
                .collect(Collectors.toList());
    }
}