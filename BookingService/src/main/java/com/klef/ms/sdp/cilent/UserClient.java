package com.klef.ms.sdp.cilent;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.klef.ms.sdp.dto.UserResponse;

@FeignClient(
        name = "USER-SERVICE",
        fallback = UserClientFallback.class
)
public interface UserClient {

    @GetMapping("/user/{id}")
    UserResponse getUserById(
            @PathVariable("id") Long id);
}