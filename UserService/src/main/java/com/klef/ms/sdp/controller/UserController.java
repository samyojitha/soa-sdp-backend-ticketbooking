
package com.klef.ms.sdp.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.ms.sdp.client.BookingClient;
import com.klef.ms.sdp.client.MovieClient;
import com.klef.ms.sdp.client.ShowClient;
import com.klef.ms.sdp.dto.LoginRequest;
import com.klef.ms.sdp.dto.UserRequest;
import com.klef.ms.sdp.dto.UserResponse;
import com.klef.ms.sdp.service.UserService;

import jakarta.validation.Valid;

@RestController
@Validated
@RequestMapping("/user")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserService service;

    @Autowired
    private BookingClient bookingClient;

    @Autowired
    private MovieClient movieClient;

    @Autowired
    private ShowClient showClient;

    // =========================
    // USER SERVICE HOME
    // =========================

    @GetMapping("/")
    public String home() {
        return "User Service Project";
    }

    @GetMapping("/test")
    public String test() {
        return "Test API Call";
    }

    // =========================
    // REGISTER USER
    // =========================

    @PostMapping("/register")
    public ResponseEntity<UserResponse> saveUser(
            @Valid @RequestBody UserRequest request) {

        return new ResponseEntity<>(
                service.saveUser(request),
                HttpStatus.CREATED);
    }

    // =========================
    // GET ALL USERS
    // =========================

    @GetMapping("/all")
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        return ResponseEntity.ok(service.getAllUsers());
    }

    // =========================
    // GET USER BY ID
    // =========================

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(
            @PathVariable Long id) {

        return ResponseEntity.ok(service.getUserById(id));
    }

    // =========================
    // UPDATE USER
    // =========================

    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UserRequest request) {

        return ResponseEntity.ok(
                service.updateUser(id, request));
    }

    // =========================
    // DELETE USER
    // =========================

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(
            @PathVariable Long id) {

        service.deleteUser(id);

        return ResponseEntity.ok(
                "User deleted successfully.");
    }

    // =========================
    // USER LOGIN
    // =========================

    @PostMapping("/login")
    public ResponseEntity<UserResponse> userLogin(
            @Valid @RequestBody LoginRequest request) {

        UserResponse response = service.userLogin(request);

        return ResponseEntity.ok(response);
    }

    // =====================================
    // USER SERVICE TO BOOKING SERVICE
    // =====================================

    @GetMapping("/bookings")
    public List<Map<String, Object>> getAllBookings() {
        return bookingClient.getAllBookings();
    }

    @GetMapping("/bookings/{id}")
    public Map<String, Object> getBookingById(
            @PathVariable Long id) {

        return bookingClient.getBookingById(id);
    }

    // =====================================
    // USER SERVICE TO MOVIE SERVICE
    // =====================================

    @GetMapping("/movies")
    public List<Map<String, Object>> getAllMovies() {
        return movieClient.getAllMovies();
    }

    @GetMapping("/movies/{id}")
    public Map<String, Object> getMovieById(
            @PathVariable Long id) {

        return movieClient.getMovieById(id);
    }

    // =====================================
    // USER SERVICE TO SHOW SERVICE
    // =====================================

    @GetMapping("/shows")
    public List<Map<String, Object>> getAllShows() {
        return showClient.getAllShows();
    }

    @GetMapping("/shows/{id}")
    public Map<String, Object> getShowById(
            @PathVariable Long id) {

        return showClient.getShowById(id);
    }
}
