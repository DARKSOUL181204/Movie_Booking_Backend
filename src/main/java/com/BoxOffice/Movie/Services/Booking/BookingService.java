package com.BoxOffice.Movie.Services.Booking;


import com.BoxOffice.Movie.Enum.BookingType;
import com.BoxOffice.Movie.Exceptions.AlreadyExistException;
import com.BoxOffice.Movie.Exceptions.ResourceNotFoundException;
import com.BoxOffice.Movie.Models.Booking;
import com.BoxOffice.Movie.Models.Seat;
import com.BoxOffice.Movie.Models.Show;
import com.BoxOffice.Movie.Models.User;
import com.BoxOffice.Movie.Repository.BookingRepository;
import com.BoxOffice.Movie.Repository.SeatRepository;
import com.BoxOffice.Movie.Repository.ShowRepository;
import com.BoxOffice.Movie.Repository.UserRepository;
import com.BoxOffice.Movie.Requests.Booking.CreateBookingRequest;
import com.BoxOffice.Movie.Requests.Booking.UpdateBookingRequest;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService implements IBookingService{

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final ShowRepository showRepository;
    private final SeatRepository seatRepository;

    @Override
    @Transactional
    public Booking createBooking(CreateBookingRequest request) {

        User user = userRepository
                .findById(request.getUserId())
                .orElseThrow(()-> new ResourceNotFoundException("User not found !!"));

        Show show = showRepository
                .findById(request.getUserId())
                .orElseThrow(()-> new ResourceNotFoundException("Show not found !!"));

        // seats
        boolean seatsTaken  = bookingRepository.existsByShowIdAndSeatIdIn(
                request.getShowId(),
                request.getSeatIds()
        );
        if (seatsTaken){
            throw new AlreadyExistException("one or more Seats are already Booked ");
        }
        List<Seat> seatsToBook = seatRepository.findAllById(request.getSeatIds());
        if(seatsToBook.size() != request.getSeatIds().size()){
            throw new ResourceNotFoundException("Some seats were not found / Invalid Seat IDs");
        }

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setShow(show);
        booking.setSeat(seatsToBook);
        booking.setTime(LocalDateTime.now());
        booking.setBookingType(BookingType.CONFIRMED);
        return bookingRepository.save(booking);
    }

    @Override
    public Booking updateBooking(UpdateBookingRequest request, Long id) {
        Booking booking  = bookingRepository
                .findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Resource not found !!"));
        booking.setBookingType(BookingType.PENDING);
        bookingRepository.save(booking);
        return booking;
    }

    @Override
    public void DeleteBooking(Long id) {
        Booking booking  = bookingRepository
                .findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Resource not found !!"));
        booking.setBookingType(BookingType.CANCELLED);
        bookingRepository.save(booking);
    }

    @Override
    public List<Booking> getAllBookingByUserId(Long userId) {
        List<Booking> bookings  = bookingRepository.getAllBookingByUserId(userId);
        if(bookings.isEmpty()){
            throw new ResourceNotFoundException("There is no Booking !");
        }
        return bookings;
    }

    @Override
    public Booking getBookingById(Long id) {
        return  bookingRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("There is no Booking !"));
    }
}
