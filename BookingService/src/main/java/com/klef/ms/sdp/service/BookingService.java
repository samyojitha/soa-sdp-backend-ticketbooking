
package com.klef.ms.sdp.service;

import java.util.List;

import com.klef.ms.sdp.dto.BookingRequest;
import com.klef.ms.sdp.dto.BookingResponse;

public interface BookingService {

    BookingResponse addBooking(BookingRequest request);

    List<BookingResponse> getAllBookings();

    BookingResponse getBookingById(Long id);

    List<BookingResponse> getBookingsByUser(Long userId);

    List<BookingResponse> getBookingsByShow(Long showId);

    BookingResponse updateBooking(Long id, BookingRequest request);

    void deleteBooking(Long id);

    BookingResponse cancelBooking(Long id);

    boolean isSeatBooked(Long showId, String seatNumber);
}
