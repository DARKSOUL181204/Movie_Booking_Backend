package com.BoxOffice.Movie.Repository;

import com.BoxOffice.Movie.Models.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingRepository  extends JpaRepository<Booking,Long> {
    List<Booking> getAllBookingByUserId(Long  userId);
    boolean existsByShowIdAndSeatIdIn(Long id, List<Long> seatIds);
}
