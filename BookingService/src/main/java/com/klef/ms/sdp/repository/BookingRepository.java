
package com.klef.ms.sdp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klef.ms.sdp.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByUserId(Long userId);

    List<Booking> findByShowId(Long showId);

    boolean existsByShowIdAndSeatNumberAndStatus(
            Long showId,
            String seatNumber,
            String status);
}
