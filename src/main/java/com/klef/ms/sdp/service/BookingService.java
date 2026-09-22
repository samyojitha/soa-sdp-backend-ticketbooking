package com.klef.ms.sdp.service;

import java.util.List;

import com.klef.ms.sdp.dto.BookingRequest;
import com.klef.ms.sdp.dto.BookingResponse;

public interface BookingService {

    // Add booking
    BookingResponse addBooking(BookingRequest request);

    // Get all bookings
    List<BookingResponse> getAllBookings();

    // Get booking by ID
    BookingResponse getBookingById(Long id);

    // Get bookings by user
    List<BookingResponse> getBookingsByUser(Long userId);

    // Get bookings by show
    List<BookingResponse> getBookingsByShow(Long showId);

    // Update booking
    BookingResponse updateBooking(
            Long id,
            BookingRequest request);

    // Delete booking
    void deleteBooking(Long id);

    // Cancel booking
    BookingResponse cancelBooking(Long id);

    // Check seat availability
    boolean isSeatBooked(
            Long showId,
            String seatNumber);
}