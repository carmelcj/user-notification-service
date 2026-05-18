package com.stackly.user_notification.controller;

import com.stackly.user_notification.dto.request.CreateUserRequest;
import com.stackly.user_notification.dto.response.ApiResponse;
import com.stackly.user_notification.dto.response.UserResponse;
import com.stackly.user_notification.service.UserService;
import com.stackly.user_notification.util.AppConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(AppConstants.USERS_PATH)
@RequiredArgsConstructor
@Tag(name = "User Management", description = "APIs for creating and retrieving users")
public class UserController {

    private final UserService userService;

    @PostMapping
    @Operation(summary = "Create a new user",
            description = "Creates a user and initialises all notification channels as disabled")
    public ResponseEntity<ApiResponse<UserResponse>> createUser(
            @Valid @RequestBody CreateUserRequest request) {

        UserResponse response = userService.createUser(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(AppConstants.USER_CREATED, response));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get user by ID")
    public ResponseEntity<ApiResponse<UserResponse>> getUserById(
            @Parameter(description = "User ID", required = true)
            @PathVariable Long id) {

        UserResponse response = userService.getUserById(id);
        return ResponseEntity.ok(ApiResponse.success(AppConstants.USER_FETCHED, response));
    }

    @GetMapping
    @Operation(summary = "List all users")
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAllUsers() {
        List<UserResponse> users = userService.getAllUsers();
        return ResponseEntity.ok(ApiResponse.success(AppConstants.USERS_FETCHED, users));
    }
}