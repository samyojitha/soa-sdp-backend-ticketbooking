package com.klef.ms.sdp.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;

import com.klef.ms.sdp.entity.Booking;
import com.klef.ms.sdp.repository.BookingRepository;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    // Add Booking
    @Transactional
    public Booking addBooking(Booking booking) {

        boolean alreadyBooked =
                bookingRepository.existsByShowIdAndSeatNumberAndStatus(
                        booking.getShowId(),
                        booking.getSeatNumber(),
                        "CONFIRMED");

        if (alreadyBooked) {
            throw new RuntimeException(
                    "Seat " + booking.getSeatNumber() + " is already booked");
        }

        booking.setBookingDate(LocalDateTime.now());
        booking.setStatus("CONFIRMED");

        return bookingRepository.save(booking);
    }

    // Display All Bookings
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    // Display Booking By ID
    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Booking not found"));
    }

    // Display bookings by user
    public List<Booking> getBookingsByUserId(Long userId) {
        return bookingRepository.findByUserId(userId);
    }

    // Display bookings by show
    public List<Booking> getBookingsByShowId(Long showId) {
        return bookingRepository.findByShowId(showId);
    }

    // Update Booking
    public Booking updateBooking(Long id, Booking newBooking) {

        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Booking not found"));

        booking.setUserId(newBooking.getUserId());
        booking.setShowId(newBooking.getShowId());
        booking.setSeatNumber(newBooking.getSeatNumber());
        booking.setAmount(newBooking.getAmount());
        booking.setStatus(newBooking.getStatus());

        return bookingRepository.save(booking);
    }

    // Delete Booking
    public String deleteBooking(Long id) {

        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Booking not found"));

        bookingRepository.delete(booking);

        return "Booking deleted successfully";
    }

    // Cancel Booking
    public Booking cancelBooking(Long id) {

        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Booking not found"));

        booking.setStatus("CANCELLED");

        return bookingRepository.save(booking);
    }

    // Check Seat
    public boolean isSeatBooked(Long showId, String seatNumber) {

        return bookingRepository
                .existsByShowIdAndSeatNumberAndStatus(
                        showId,
                        seatNumber,
                        "CONFIRMED");
    }
}





