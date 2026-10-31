
package com.klef.ms.sdp.client;

import java.util.List;
import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "BookingService")
public interface BookingClient {

    @GetMapping("/booking/")
    String home();

    @GetMapping("/booking/all")
    List<Map<String, Object>> getAllBookings();

    @GetMapping("/booking/{id}")
    Map<String, Object> getBookingById(
        @PathVariable("id") Long id);
}
