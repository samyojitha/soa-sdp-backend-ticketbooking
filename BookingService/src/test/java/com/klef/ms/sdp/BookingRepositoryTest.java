package com.klef.ms.sdp;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import com.klef.ms.sdp.entity.Booking;
import com.klef.ms.sdp.repository.BookingRepository;

@DataJpaTest
@AutoConfigureTestDatabase(
    replace = AutoConfigureTestDatabase.Replace.NONE
)
public class BookingRepositoryTest {

    @Autowired
    private BookingRepository repository;

    // Test 1: Find All Bookings
    @Test
    void testFindAllBookings() {

        List<Booking> bookings = repository.findAll();

        assertNotNull(bookings);
        assertFalse(bookings.isEmpty());

        System.out.println("Total Bookings: " + bookings.size());
    }

    // Test 2: Find Booking By ID
    @Test
    void testFindBookingById() {

        List<Booking> bookings = repository.findAll();

        assertFalse(bookings.isEmpty());

        Long id = bookings.get(0).getBookingId();

        Optional<Booking> booking = repository.findById(id);

        assertTrue(booking.isPresent());
        assertEquals(id, booking.get().getBookingId());

        System.out.println("Booking ID: " + id);
    }

    // Test 3: Invalid Booking ID
    @Test
    void testFindBookingByInvalidId() {

        Optional<Booking> booking = repository.findById(-1L);

        assertFalse(booking.isPresent());

        System.out.println("Invalid Booking ID Test Passed");
    }

    // Test 4: Database Connection
    @Test
    void testDatabaseConnection() {

        long count = repository.count();

        assertTrue(count >= 0);

        System.out.println("Database Count: " + count);
    }

    // Test 5: Booking Details
    @Test
    void testBookingDetails() {

        List<Booking> bookings = repository.findAll();

        assertFalse(bookings.isEmpty());

        Booking booking = bookings.get(0);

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

    // Test 6: Find Bookings By User
    @Test
    void testFindBookingsByUser() {

        List<Booking> bookings = repository.findAll();

        assertFalse(bookings.isEmpty());

        Long userId = bookings.get(0).getUserId();

        List<Booking> result = repository.findByUserId(userId);

        assertFalse(result.isEmpty());

        for (Booking booking : result) {
            assertEquals(userId, booking.getUserId());
        }

        System.out.println("User Bookings: " + result.size());
    }

    // Test 7: Find Bookings By Show
    @Test
    void testFindBookingsByShow() {

        List<Booking> bookings = repository.findAll();

        assertFalse(bookings.isEmpty());

        Long showId = bookings.get(0).getShowId();

        List<Booking> result = repository.findByShowId(showId);

        assertFalse(result.isEmpty());

        for (Booking booking : result) {
            assertEquals(showId, booking.getShowId());
        }

        System.out.println("Show Bookings: " + result.size());
    }

    // Test 8: Total Booking Count
    @Test
    void testTotalBookingCount() {

        long count = repository.count();

        assertEquals(count, repository.findAll().size());

        System.out.println("Total Booking Count: " + count);
    }
}