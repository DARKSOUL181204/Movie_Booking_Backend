package com.BoxOffice.Movie.Services.Seat;

import com.BoxOffice.Movie.Models.Booking;
import com.BoxOffice.Movie.Models.Seat;
import com.BoxOffice.Movie.Models.Show;

import java.math.BigDecimal;
import java.util.List;

public interface ISeatService {

    Seat getSeatById(Long id);
    List<Seat> getAllSeatsByShowId(Long showId);
    List<Seat> getSeatsByBookingId(Long bookingId);
}
