package com.klef.ms.sdp.cilent;

import org.springframework.stereotype.Component;

import com.klef.ms.sdp.dto.ShowResponse;

@Component
public class ShowClientFallback implements ShowClient {

    @Override
    public ShowResponse getShowById(Long id) {

        throw new RuntimeException(
                "Show Service is currently unavailable");
    }
}