package com.BoxOffice.Movie.Requests.Booking;

import lombok.Data;

import java.util.List;

@Data
public class CreateBookingRequest {
    private Long userId;
    private Long showId;
    private List<Long> seatIds;
}
