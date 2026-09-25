package com.klef.ms.sdp.cilent;

import org.springframework.stereotype.Component;

import com.klef.ms.sdp.dto.UserResponse;

@Component
public class UserClientFallback implements UserClient {

    @Override
    public UserResponse getUserById(Long id) {

        return UserResponse.builder()
                .userId(id)
                .name("User Service unavailable")
                .email("")
                .phone("")
                .build();
    }
}