package com.stackly.user_notification.mapper;

import com.stackly.user_notification.dto.response.UserResponse;
import com.stackly.user_notification.entity.User;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    private final ModelMapper modelMapper;

    public UserMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public UserResponse toResponse(User user) {
        return modelMapper.map(user, UserResponse.class);
    }
}