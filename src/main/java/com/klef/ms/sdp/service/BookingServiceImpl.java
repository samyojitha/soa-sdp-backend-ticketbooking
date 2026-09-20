package com.klef.ms.sdp.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
    @Transactional
    public BookingResponse addBooking(BookingRequest request) {

        boolean booked = bookingRepository
                .existsByShowIdAndSeatNumberAndStatus(
                        request.getShowId(),
                        request.getSeatNumber(),
                        "CONFIRMED");

        if (booked) {
            throw new RuntimeException("Seat already booked");
        }

        Booking booking = new Booking();

        booking.setBookingId(null);
        booking.setUserId(request.getUserId());
        booking.setShowId(request.getShowId());
        booking.setSeatNumber(request.getSeatNumber());
        booking.setAmount(request.getAmount());
        booking.setStatus("CONFIRMED");
        booking.setBookingDate(LocalDateTime.now());

        Booking savedBooking = bookingRepository.save(booking);

        return convertToResponse(savedBooking);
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
                        new RuntimeException("Booking not found"));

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
    public BookingResponse updateBooking(
            Long id,
            BookingRequest request) {

        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Booking not found"));

        booking.setUserId(request.getUserId());
        booking.setShowId(request.getShowId());
        booking.setSeatNumber(request.getSeatNumber());
        booking.setAmount(request.getAmount());

        Booking updatedBooking = bookingRepository.save(booking);

        return convertToResponse(updatedBooking);
    }

    @Override
    public void deleteBooking(Long id) {

        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Booking not found"));

        bookingRepository.delete(booking);
    }

    @Override
    public BookingResponse cancelBooking(Long id) {

        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Booking not found"));

        booking.setStatus("CANCELLED");

        Booking cancelledBooking =
                bookingRepository.save(booking);

        return convertToResponse(cancelledBooking);
    }

    @Override
    public boolean isSeatBooked(
            Long showId,
            String seatNumber) {

        return bookingRepository
                .existsByShowIdAndSeatNumberAndStatus(
                        showId,
                        seatNumber,
                        "CONFIRMED");
    }

    private BookingResponse convertToResponse(Booking booking) {

        return BookingResponse.builder()
                .bookingId(booking.getBookingId())
                .userId(booking.getUserId())
                .showId(booking.getShowId())
                .seatNumber(booking.getSeatNumber())
                .amount(booking.getAmount())
                .status(booking.getStatus())
                .bookingDate(booking.getBookingDate())
                .build();
    }
}