package com.BoxOffice.Movie.Services.Seat;
import com.BoxOffice.Movie.Exceptions.ResourceNotFoundException;
import com.BoxOffice.Movie.Models.Seat;
import com.BoxOffice.Movie.Repository.SeatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SeatService implements ISeatService {

    private final SeatRepository seatRepository;

    @Override
    public Seat getSeatById(Long id) {
        return seatRepository
                .findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Seat Id not Found"));
    }

    @Override
    public List<Seat> getAllSeatsByShowId(Long showId) {
        List<Seat>  seats  = seatRepository.findAllByShowId(showId);
        if(seats.isEmpty()){
            throw new ResourceNotFoundException("seats not found !");
        }
        return seats;
    }

    @Override
    public List<Seat> getSeatsByBookingId(Long bookingId) {
        List<Seat>  seats  = seatRepository.findAllByBookingId(bookingId);
        if(seats.isEmpty()){
            throw new ResourceNotFoundException("seats not found !");
        }
        return seats;
    }
}
