package com.BoxOffice.Movie.Services.Movie;

import com.BoxOffice.Movie.Models.Movie;
import com.BoxOffice.Movie.Models.Show;
import com.BoxOffice.Movie.Requests.Movie.CreateMovieRequest;
import com.BoxOffice.Movie.Requests.Movie.UpdateMovieRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public interface IMovieService {
    Movie createMovie(CreateMovieRequest request);
    Movie updateMovie(UpdateMovieRequest request, Long id);
    void deleteMovieById(Long id);
    Movie getMovieById(Long id);

    Movie getMovieByExactTitle(String title);
    List<Movie> getMovieByKeyword(String keyword);
    List<Movie> getMoviesByGenre(String genre);
    List<Show> getShowTimeByMovieId(Long id);


}
