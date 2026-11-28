package com.klef.ms.sdp;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.klef.ms.sdp.dto.BookingResponse;
import com.klef.ms.sdp.repository.BookingRepository;
import com.klef.ms.sdp.service.BookingService;

@SpringBootTest(properties = {
    "eureka.client.enabled=false",
    "spring.cloud.discovery.enabled=false",
    "spring.jpa.hibernate.ddl-auto=validate"
})
public class BookingServiceIntegrationTest {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private BookingRepository repository;

    // Test 1: Service Injection
    @Test
    void testServiceInjection() {

        assertNotNull(bookingService);

        System.out.println("Booking Service Injected Successfully");
    }

    // Test 2: Get All Bookings
    @Test
    void testGetAllBookings() {

        List<BookingResponse> bookings =
                bookingService.getAllBookings();

        assertNotNull(bookings);
        assertFalse(bookings.isEmpty());

        System.out.println("Total Bookings: " + bookings.size());
    }

    // Test 3: Get Booking By ID
    @Test
    void testGetBookingById() {

        List<BookingResponse> bookings =
                bookingService.getAllBookings();

        assertFalse(bookings.isEmpty());

        Long id = bookings.get(0).getBookingId();

        BookingResponse booking =
                bookingService.getBookingById(id);

        assertNotNull(booking);
        assertEquals(id, booking.getBookingId());

        System.out.println("Booking ID: " + id);
    }

    // Test 4: Invalid Booking ID
    @Test
    void testInvalidBookingId() {

        assertThrows(
                RuntimeException.class,
                () -> bookingService.getBookingById(-1L)
        );

        System.out.println("Invalid Booking ID Test Passed");
    }

    // Test 5: Booking Details
    @Test
    void testBookingDetails() {

        List<BookingResponse> bookings =
                bookingService.getAllBookings();

        assertFalse(bookings.isEmpty());

        BookingResponse booking = bookings.get(0);

        assertNotNull(booking.getBookingId());
        assertNotNull(booking.getUserId());
        assertNotNull(booking.getShowId());
        assertNotNull(booking.getSeatNumber());
        assertNotNull(booking.getStatus());

        System.out.println("Booking ID: " + booking.getBookingId());
        System.out.println("User ID: " + booking.getUserId());
        System.out.println("Show ID: " + booking.getShowId());
        System.out.println("Seat Number: " + booking.getSeatNumber());
        System.out.println("Status: " + booking.getStatus());
    }

    // Test 6: Booking Count
    @Test
    void testBookingCount() {

        long databaseCount = repository.count();

        long serviceCount =
                bookingService.getAllBookings().size();

        assertEquals(databaseCount, serviceCount);

        System.out.println("Database Count: " + databaseCount);
        System.out.println("Service Count: " + serviceCount);
    }

    // Test 7: Delete Invalid Booking
    @Test
    void testDeleteInvalidBooking() {

        assertThrows(
                RuntimeException.class,
                () -> bookingService.deleteBooking(-1L)
        );

        System.out.println("Invalid Booking Deletion Test Passed");
    }

    // Test 8: Get Bookings By User
    @Test
    void testGetBookingsByUser() {

        List<BookingResponse> bookings =
                bookingService.getAllBookings();

        assertFalse(bookings.isEmpty());

        Long userId = bookings.get(0).getUserId();

        List<BookingResponse> result =
                bookingService.getBookingsByUser(userId);

        assertFalse(result.isEmpty());

        for (BookingResponse booking : result) {
            assertEquals(userId, booking.getUserId());
        }

        System.out.println("User Bookings: " + result.size());
    }

    // Test 9: Get Bookings By Show
    @Test
    void testGetBookingsByShow() {

        List<BookingResponse> bookings =
                bookingService.getAllBookings();

        assertFalse(bookings.isEmpty());

        Long showId = bookings.get(0).getShowId();

        List<BookingResponse> result =
                bookingService.getBookingsByShow(showId);

        assertFalse(result.isEmpty());

        for (BookingResponse booking : result) {
            assertEquals(showId, booking.getShowId());
        }

        System.out.println("Show Bookings: " + result.size());
    }
}