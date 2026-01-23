package com.BoxOffice.Movie.Services.Show;

import com.BoxOffice.Movie.Exceptions.ResourceNotFoundException;
import com.BoxOffice.Movie.Models.Show;
import com.BoxOffice.Movie.Repository.ShowRepository;
import com.BoxOffice.Movie.Requests.Show.CreateShowRequest;
import com.BoxOffice.Movie.Requests.Show.UpdateShowRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ShowService implements IShowService{

    private final ShowRepository showRepository;

    @Override
    public Show createShow(CreateShowRequest request) {
        return null;
    }

    @Override
    public Show UpdateShow(UpdateShowRequest request, Long id) {
        return null;
    }

    @Override
    public void deleteShow(Long id) {
        showRepository.deleteById(id);
    }

    @Override
    public List<Show> getShowsByMovieId(Long movieId) {
        return showRepository.getShowsByMovieId(movieId);
    }

    @Override
    public List<Show> getShowsByStartTime(LocalDate startTime) {
        return showRepository.getShowsByStartTime(startTime);
    }

    @Override
    public List<Show> getShowsByHallId(Long hallId) {

        return showRepository.getShowsByHallId(hallId);
    }

    @Override
    public List<Show> getActiveShowsByMovieId(Long movieId) {
        return showRepository.getActiveShowsByMovieId(movieId);
    }
}
