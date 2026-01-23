package com.BoxOffice.Movie.Services.Show;

import com.BoxOffice.Movie.Models.Show;
import com.BoxOffice.Movie.Requests.Show.CreateShowRequest;
import com.BoxOffice.Movie.Requests.Show.UpdateShowRequest;

import java.time.LocalDate;
import java.util.List;

public interface IShowService {
    Show createShow(CreateShowRequest request);
    Show UpdateShow(UpdateShowRequest request, Long id);
    void deleteShow(Long id);

    List<Show> getShowsByMovieId(Long movieId);
    List<Show> getShowsByStartTime(LocalDate startTime);
    List<Show> getShowsByHallId(Long hallId);
    List<Show> getActiveShowsByMovieId(Long movieId);
}
