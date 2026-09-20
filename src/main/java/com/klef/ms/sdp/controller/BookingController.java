package com.klef.ms.sdp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klef.ms.sdp.entity.Booking;
import com.klef.ms.sdp.service.BookingService;

@RestController
@RequestMapping("/booking")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }
    
    @GetMapping("/") 
    public String home()
    {
      return "Booking service project";
    } 

    // Add Booking
    @PostMapping("/add")
    public ResponseEntity<Booking> addBooking(
            @RequestBody Booking booking) {

        return ResponseEntity.ok(
                bookingService.addBooking(booking));
    }

    // Display All Bookings
    @GetMapping("/all")
    public ResponseEntity<List<Booking>> getAllBookings() {

        return ResponseEntity.ok(
                bookingService.getAllBookings());
    }

    // Display Booking By ID
    @GetMapping("/{id}")
    public ResponseEntity<Booking> getBookingById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                bookingService.getBookingById(id));
    }

    // Display bookings by user
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Booking>> getBookingsByUserId(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                bookingService.getBookingsByUserId(userId));
    }

    // Display bookings by show
    @GetMapping("/show/{showId}")
    public ResponseEntity<List<Booking>> getBookingsByShowId(
            @PathVariable Long showId) {

        return ResponseEntity.ok(
                bookingService.getBookingsByShowId(showId));
    }

    // Update Booking
    @PutMapping("/update/{id}")
    public ResponseEntity<Booking> updateBooking(
            @PathVariable Long id,
            @RequestBody Booking booking) {

        return ResponseEntity.ok(
                bookingService.updateBooking(id, booking));
    }

    // Delete Booking
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteBooking(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                bookingService.deleteBooking(id));
    }

    // Cancel Booking
    @PutMapping("/cancel/{id}")
    public ResponseEntity<Booking> cancelBooking(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                bookingService.cancelBooking(id));
    }

    // Check Seat
    @GetMapping("/seat/check")
    public ResponseEntity<String> checkSeat(
            @RequestParam Long showId,
            @RequestParam String seatNumber) {

        boolean booked =
                bookingService.isSeatBooked(
                        showId, seatNumber);

        if (booked) {
            return ResponseEntity.ok(
                    "Seat " + seatNumber + " is already booked");
        }

        return ResponseEntity.ok(
                "Seat " + seatNumber + " is available");
    }
}