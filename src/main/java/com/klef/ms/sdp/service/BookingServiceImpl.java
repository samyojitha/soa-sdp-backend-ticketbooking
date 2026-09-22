package com.klef.ms.sdp.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Collections;

import org.springframework.stereotype.Service;

import com.klef.ms.sdp.dto.BookingRequest;
import com.klef.ms.sdp.dto.BookingResponse;
import com.klef.ms.sdp.entity.Booking;
import com.klef.ms.sdp.repository.BookingRepository;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;

    public BookingServiceImpl(
            BookingRepository bookingRepository) {

        this.bookingRepository = bookingRepository;
    }

    // ==========================================
    // ADD BOOKING
    // ==========================================

    @Override
    @CircuitBreaker(
            name = "bookingService",
            fallbackMethod = "addBookingFallback"
    )
    public BookingResponse addBooking(
            BookingRequest request) {

        Booking booking = new Booking();

        booking.setBookingId(null);
        booking.setUserId(request.getUserId());
        booking.setShowId(request.getShowId());
        booking.setSeatNumber(request.getSeatNumber());
        booking.setAmount(request.getAmount());
        booking.setStatus("CONFIRMED");
        booking.setBookingDate(LocalDateTime.now());

        Booking savedBooking =
                bookingRepository.save(booking);

        System.out.println(
                "Booking added successfully");

        System.out.println(savedBooking);

        return convertToResponse(savedBooking);
    }

    // ==========================================
    // ADD BOOKING FALLBACK
    // ==========================================

    public BookingResponse addBookingFallback(
            BookingRequest request,
            Throwable throwable) {

        System.out.println(
                "============================");

        System.out.println(
                "Booking Service is unavailable");

        System.out.println(
                "Circuit Breaker fallback is executed");

        System.out.println(
                "============================");

        return null;
    }

    // ==========================================
    // GET ALL BOOKINGS
    // ==========================================

    @Override
    @CircuitBreaker(
            name = "bookingService",
            fallbackMethod = "getAllBookingsFallback"
    )
    public List<BookingResponse> getAllBookings() {

        List<BookingResponse> bookings =
                bookingRepository
                        .findAll()
                        .stream()
                        .map(this::convertToResponse)
                        .toList();

        System.out.println(
                "Booking data received successfully");

        System.out.println(bookings);

        return bookings;
    }

    // ==========================================
    // GET ALL BOOKINGS FALLBACK
    // ==========================================

    public List<BookingResponse>
    getAllBookingsFallback(
            Throwable throwable) {

        System.out.println(
                "============================");

        System.out.println(
                "Booking Service is unavailable");

        System.out.println(
                "Circuit Breaker fallback is executed");

        System.out.println(
                "============================");

        return Collections.emptyList();
    }

    // ==========================================
    // GET BOOKING BY ID
    // ==========================================

    @Override
    @CircuitBreaker(
            name = "bookingService",
            fallbackMethod = "getBookingByIdFallback"
    )
    public BookingResponse getBookingById(
            Long id) {

        Booking booking =
                bookingRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Booking not found"));

        return convertToResponse(booking);
    }

    // ==========================================
    // GET BOOKING BY ID FALLBACK
    // ==========================================

    public BookingResponse getBookingByIdFallback(
            Long id,
            Throwable throwable) {

        System.out.println(
                "============================");

        System.out.println(
                "Booking Service is unavailable");

        System.out.println(
                "Circuit Breaker fallback is executed");

        System.out.println(
                "============================");

        return null;
    }

    // ==========================================
    // GET BOOKINGS BY USER
    // ==========================================

    @Override
    @CircuitBreaker(
            name = "bookingService",
            fallbackMethod = "getBookingsByUserFallback"
    )
    public List<BookingResponse>
    getBookingsByUser(Long userId) {

        return bookingRepository
                .findByUserId(userId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // ==========================================
    // GET BOOKINGS BY USER FALLBACK
    // ==========================================

    public List<BookingResponse>
    getBookingsByUserFallback(
            Long userId,
            Throwable throwable) {

        System.out.println(
                "Booking Service is unavailable");

        System.out.println(
                "Circuit Breaker fallback is executed");

        return Collections.emptyList();
    }

    // ==========================================
    // GET BOOKINGS BY SHOW
    // ==========================================

    @Override
    @CircuitBreaker(
            name = "bookingService",
            fallbackMethod = "getBookingsByShowFallback"
    )
    public List<BookingResponse>
    getBookingsByShow(Long showId) {

        return bookingRepository
                .findByShowId(showId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // ==========================================
    // GET BOOKINGS BY SHOW FALLBACK
    // ==========================================

    public List<BookingResponse>
    getBookingsByShowFallback(
            Long showId,
            Throwable throwable) {

        System.out.println(
                "Booking Service is unavailable");

        System.out.println(
                "Circuit Breaker fallback is executed");

        return Collections.emptyList();
    }

    // ==========================================
    // UPDATE BOOKING
    // ==========================================

    @Override
    @CircuitBreaker(
            name = "bookingService",
            fallbackMethod = "updateBookingFallback"
    )
    public BookingResponse updateBooking(
            Long id,
            BookingRequest request) {

        Booking booking =
                bookingRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Booking not found"));

        booking.setUserId(request.getUserId());
        booking.setShowId(request.getShowId());
        booking.setSeatNumber(request.getSeatNumber());
        booking.setAmount(request.getAmount());

        Booking updatedBooking =
                bookingRepository.save(booking);

        return convertToResponse(updatedBooking);
    }

    // ==========================================
    // UPDATE BOOKING FALLBACK
    // ==========================================

    public BookingResponse updateBookingFallback(
            Long id,
            BookingRequest request,
            Throwable throwable) {

        System.out.println(
                "Booking Service is unavailable");

        System.out.println(
                "Circuit Breaker fallback is executed");

        return null;
    }

    // ==========================================
    // DELETE BOOKING
    // ==========================================

    @Override
    @CircuitBreaker(
            name = "bookingService",
            fallbackMethod = "deleteBookingFallback"
    )
    public void deleteBooking(Long id) {

        Booking booking =
                bookingRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Booking not found"));

        bookingRepository.delete(booking);

        System.out.println(
                "Booking deleted successfully");
    }

    // ==========================================
    // DELETE BOOKING FALLBACK
    // ==========================================

    public void deleteBookingFallback(
            Long id,
            Throwable throwable) {

        System.out.println(
                "Booking Service is unavailable");

        System.out.println(
                "Circuit Breaker fallback is executed");
    }

    // ==========================================
    // CANCEL BOOKING
    // ==========================================

    @Override
    @CircuitBreaker(
            name = "bookingService",
            fallbackMethod = "cancelBookingFallback"
    )
    public BookingResponse cancelBooking(
            Long id) {

        Booking booking =
                bookingRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Booking not found"));

        booking.setStatus("CANCELLED");

        Booking cancelledBooking =
                bookingRepository.save(booking);

        return convertToResponse(
                cancelledBooking);
    }

    // ==========================================
    // CANCEL BOOKING FALLBACK
    // ==========================================

    public BookingResponse cancelBookingFallback(
            Long id,
            Throwable throwable) {

        System.out.println(
                "Booking Service is unavailable");

        System.out.println(
                "Circuit Breaker fallback is executed");

        return null;
    }

    // ==========================================
    // CHECK SEAT
    // ==========================================

    @Override
    @CircuitBreaker(
            name = "bookingService",
            fallbackMethod = "isSeatBookedFallback"
    )
    public boolean isSeatBooked(
            Long showId,
            String seatNumber) {

        return bookingRepository
                .existsByShowIdAndSeatNumberAndStatus(
                        showId,
                        seatNumber,
                        "CONFIRMED");
    }

    // ==========================================
    // CHECK SEAT FALLBACK
    // ==========================================

    public boolean isSeatBookedFallback(
            Long showId,
            String seatNumber,
            Throwable throwable) {

        System.out.println(
                "Booking Service is unavailable");

        System.out.println(
                "Circuit Breaker fallback is executed");

        return false;
    }

    // ==========================================
    // CONVERT TO RESPONSE
    // ==========================================

    private BookingResponse convertToResponse(
            Booking booking) {

        return BookingResponse
                .builder()
                .bookingId(
                        booking.getBookingId())
                .userId(
                        booking.getUserId())
                .showId(
                        booking.getShowId())
                .seatNumber(
                        booking.getSeatNumber())
                .amount(
                        booking.getAmount())
                .status(
                        booking.getStatus())
                .bookingDate(
                        booking.getBookingDate())
                .build();
    }
}