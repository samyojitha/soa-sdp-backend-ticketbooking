package com.klef.ms.sdp.cilent;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.klef.ms.sdp.dto.ShowResponse;

@FeignClient(
        name = "SHOW-SERVICE",
        fallback = ShowClientFallback.class
)
public interface ShowClient {

    @GetMapping("/show/{id}")
    ShowResponse getShowById(
            @PathVariable("id") Long id);
}