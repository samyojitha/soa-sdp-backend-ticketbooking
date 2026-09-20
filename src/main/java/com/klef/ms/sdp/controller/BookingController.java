package com.klef.ms.sdp.controller;

import java.util.List;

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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.klef.ms.sdp.dto.BookingRequest;
import com.klef.ms.sdp.dto.BookingResponse;
import com.klef.ms.sdp.service.BookingService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/booking")
@Validated
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping("/")
    public String home() {
        return "Booking service project";
    }

    @PostMapping("/add")
    public ResponseEntity<BookingResponse> addBooking(
            @Valid @RequestBody BookingRequest request) {

        BookingResponse response =
                bookingService.addBooking(request);

        return new ResponseEntity<>(
                response,
                HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<BookingResponse>> getAllBookings() {

        return ResponseEntity.ok(
                bookingService.getAllBookings());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookingResponse> getBookingById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                bookingService.getBookingById(id));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<BookingResponse>> getBookingsByUser(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                bookingService.getBookingsByUser(userId));
    }

    @GetMapping("/show/{showId}")
    public ResponseEntity<List<BookingResponse>> getBookingsByShow(
            @PathVariable Long showId) {

        return ResponseEntity.ok(
                bookingService.getBookingsByShow(showId));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<BookingResponse> updateBooking(
            @PathVariable Long id,
            @Valid @RequestBody BookingRequest request) {

        return ResponseEntity.ok(
                bookingService.updateBooking(id, request));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteBooking(
            @PathVariable Long id) {

        bookingService.deleteBooking(id);

        return ResponseEntity.ok(
                "Booking deleted successfully");
    }

    @PutMapping("/cancel/{id}")
    public ResponseEntity<BookingResponse> cancelBooking(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                bookingService.cancelBooking(id));
    }

    @GetMapping("/seat/check")
    public ResponseEntity<Boolean> checkSeat(
            @RequestParam Long showId,
            @RequestParam String seatNumber) {

        boolean booked =
                bookingService.isSeatBooked(
                        showId,
                        seatNumber);

        return ResponseEntity.ok(booked);
    }
}