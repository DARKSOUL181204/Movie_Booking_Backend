package com.BoxOffice.Movie.Repository;

import com.BoxOffice.Movie.Models.Seat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface SeatRepository  extends JpaRepository<Seat,Long> {
    List<Seat> findAllByShowId(Long showId);

    List<Seat> findAllByBookingId(Long bookingId);
}
