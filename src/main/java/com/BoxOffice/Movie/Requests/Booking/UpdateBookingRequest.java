package com.BoxOffice.Movie.Requests.Booking;

import com.BoxOffice.Movie.Enum.BookingType;
import lombok.Data;

@Data
public class UpdateBookingRequest {
 private BookingType bookingType;
}
