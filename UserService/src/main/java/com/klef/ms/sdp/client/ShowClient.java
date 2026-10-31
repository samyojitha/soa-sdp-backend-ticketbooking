
package com.klef.ms.sdp.client;

import java.util.List;
import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ShowService")
public interface ShowClient {

    @GetMapping("/show/")
    String home();

    @GetMapping("/show/displayall")
    List<Map<String, Object>> getAllShows();

    @GetMapping("/show/display/{id}")
    Map<String, Object> getShowById(
        @PathVariable("id") Long id);
}
