package com.klef.ms.sdp.cilent;

import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "SHOW-SERVICE")
public interface ShowClient {

    @GetMapping("/show/{id}")
    Map<String, Object> getShowById(
            @PathVariable("id") Long id);
}