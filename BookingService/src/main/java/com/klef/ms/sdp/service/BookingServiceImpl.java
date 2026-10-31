
package com.klef.ms.sdp.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.klef.ms.sdp.dto.BookingRequest;
import com.klef.ms.sdp.dto.BookingResponse;
import com.klef.ms.sdp.entity.Booking;
import com.klef.ms.sdp.repository.BookingRepository;

@Service
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;

    public BookingServiceImpl(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    @Override
    public BookingResponse addBooking(BookingRequest request) {
        Booking booking = new Booking();

        booking.setUserId(request.getUserId());
        booking.setShowId(request.getShowId());
        booking.setSeatNumber(request.getSeatNumber());
        booking.setAmount(request.getAmount());
        booking.setStatus("CONFIRMED");
        booking.setBookingDate(LocalDateTime.now());

        return convertToResponse(bookingRepository.save(booking));
    }

    @Override
    public List<BookingResponse> getAllBookings() {
        return bookingRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @Override
    public BookingResponse getBookingById(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Booking not found: " + id));

        return convertToResponse(booking);
    }

    @Override
    public List<BookingResponse> getBookingsByUser(Long userId) {
        return bookingRepository.findByUserId(userId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @Override
    public List<BookingResponse> getBookingsByShow(Long showId) {
        return bookingRepository.findByShowId(showId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @Override
    public BookingResponse updateBooking(Long id, BookingRequest request) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Booking not found: " + id));

        booking.setUserId(request.getUserId());
        booking.setShowId(request.getShowId());
        booking.setSeatNumber(request.getSeatNumber());
        booking.setAmount(request.getAmount());

        return convertToResponse(bookingRepository.save(booking));
    }

    @Override
    public void deleteBooking(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Booking not found: " + id));

        bookingRepository.delete(booking);
    }

    @Override
    public BookingResponse cancelBooking(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Booking not found: " + id));

        booking.setStatus("CANCELLED");

        return convertToResponse(bookingRepository.save(booking));
    }

    @Override
    public boolean isSeatBooked(Long showId, String seatNumber) {
        return bookingRepository
                .existsByShowIdAndSeatNumberAndStatus(
                        showId, seatNumber, "CONFIRMED");
    }

    private BookingResponse convertToResponse(Booking booking) {
        BookingResponse response = new BookingResponse();

        response.setBookingId(booking.getBookingId());
        response.setUserId(booking.getUserId());
        response.setShowId(booking.getShowId());
        response.setSeatNumber(booking.getSeatNumber());
        response.setAmount(booking.getAmount());
        response.setStatus(booking.getStatus());
        response.setBookingDate(booking.getBookingDate());

        return response;
    }
}
