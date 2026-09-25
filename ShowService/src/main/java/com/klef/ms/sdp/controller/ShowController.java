package com.klef.ms.sdp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.ms.sdp.dto.ShowRequest;
import com.klef.ms.sdp.dto.ShowResponse;
import com.klef.ms.sdp.service.ShowService;

import jakarta.validation.Valid;

@RestController
@Validated
@RequestMapping("/show")
public class ShowController 
{
    @Autowired
    private ShowService service;

    @Value("${server.port}")
    private String port;

    @GetMapping("/")
    public String home()
    {
        return "Show Service Project";
    }

    @GetMapping("/instance")
    public String instance()
    {
        return "Show Service instance running on port: " + port;
    }

    @PostMapping("/add")
    public ResponseEntity<ShowResponse> saveShow(@Valid @RequestBody ShowRequest request) 
    {
        return new ResponseEntity<>(service.saveShow(request), HttpStatus.CREATED);
    }

    @GetMapping("/displayall")
    public ResponseEntity<List<ShowResponse>> getAllShows() 
    {
        System.out.println("Show Service instance running on port: " + port);
        return ResponseEntity.ok(service.getAllShows());
    }

    @GetMapping("/display/{id}")
    public ResponseEntity<ShowResponse> getShowById(@PathVariable Long id) 
    {
        return ResponseEntity.ok(service.getShowById(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ShowResponse> updateShow(
            @PathVariable Long id,
            @Valid @RequestBody ShowRequest request) 
    {
        return ResponseEntity.ok(service.updateShow(id, request));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteShow(@PathVariable Long id) 
    {
        service.deleteShow(id);
        return ResponseEntity.ok("Show deleted successfully.");
    }
}