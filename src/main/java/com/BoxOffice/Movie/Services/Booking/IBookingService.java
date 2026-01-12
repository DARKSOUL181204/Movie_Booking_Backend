package com.BoxOffice.Movie.Services.Booking;

import com.BoxOffice.Movie.Models.Booking;
import com.BoxOffice.Movie.Requests.Booking.CreateBookingRequest;
import com.BoxOffice.Movie.Requests.Booking.UpdateBookingRequest;

import java.util.List;

public interface IBookingService {

    Booking createBooking(CreateBookingRequest request);
    Booking updateBooking(UpdateBookingRequest request, Long id);
    void DeleteBooking(Long id);
    List<Booking> getAllBookingByUserId(Long userId);
    Booking getBookingById(Long id);
}
