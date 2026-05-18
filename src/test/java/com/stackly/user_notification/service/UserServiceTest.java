package com.stackly.user_notification.service;

import com.stackly.user_notification.dto.request.CreateUserRequest;
import com.stackly.user_notification.dto.response.UserResponse;
import com.stackly.user_notification.entity.User;
import com.stackly.user_notification.exception.UserNotFoundException;
import com.stackly.user_notification.mapper.UserMapper;
import com.stackly.user_notification.repository.NotificationPreferenceRepository;
import com.stackly.user_notification.repository.UserRepository;
import com.stackly.user_notification.service.impl.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock private UserRepository userRepository;
    @Mock private NotificationPreferenceRepository preferenceRepository;
    @Mock private UserMapper userMapper;

    @InjectMocks private UserServiceImpl userService;

    private User sampleUser;
    private UserResponse sampleResponse;

    @BeforeEach
    void setUp() {
        sampleUser = User.builder()
                .id(1L)
                .name("Jane Doe")
                .email("jane@example.com")
                .phone("+911234567890")
                .build();

        sampleResponse = UserResponse.builder()
                .id(1L)
                .name("Jane Doe")
                .email("jane@example.com")
                .phone("+911234567890")
                .build();
    }

    @Test
    @DisplayName("createUser: should save user and initialise default preferences")
    void shouldCreateUserAndInitialisePreferences() {
        CreateUserRequest request = new CreateUserRequest("Jane Doe", "jane@example.com", "+911234567890");

        when(userRepository.existsByEmail(request.getEmail())).thenReturn(false);
        when(userRepository.save(any(User.class))).thenReturn(sampleUser);
        when(preferenceRepository.saveAll(any())).thenReturn(List.of());
        when(userMapper.toResponse(sampleUser)).thenReturn(sampleResponse);

        UserResponse result = userService.createUser(request);

        assertThat(result.getEmail()).isEqualTo("jane@example.com");
        verify(preferenceRepository, times(1)).saveAll(any());
    }

    @Test
    @DisplayName("createUser: should throw when email already exists")
    void shouldThrowWhenEmailAlreadyExists() {
        CreateUserRequest request = new CreateUserRequest("Jane Doe", "jane@example.com", "+911234567890");
        when(userRepository.existsByEmail(request.getEmail())).thenReturn(true);

        assertThatThrownBy(() -> userService.createUser(request))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("getUserById: should return user when found")
    void shouldReturnUserWhenFound() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(sampleUser));
        when(userMapper.toResponse(sampleUser)).thenReturn(sampleResponse);

        UserResponse result = userService.getUserById(1L);
        assertThat(result.getId()).isEqualTo(1L);
    }

    @Test
    @DisplayName("getUserById: should throw when user not found")
    void shouldThrowWhenUserNotFound() {
        when(userRepository.findById(99L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> userService.getUserById(99L))
                .isInstanceOf(UserNotFoundException.class);
    }

    @Test
    @DisplayName("getAllUsers: should return list of users")
    void shouldReturnListOfUsers() {
        when(userRepository.findAll()).thenReturn(List.of(sampleUser));
        when(userMapper.toResponse(sampleUser)).thenReturn(sampleResponse);

        List<UserResponse> result = userService.getAllUsers();
        assertThat(result).hasSize(1);
    }
}