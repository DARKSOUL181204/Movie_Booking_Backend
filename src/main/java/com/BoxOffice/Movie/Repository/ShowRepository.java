package com.BoxOffice.Movie.Repository;

import com.BoxOffice.Movie.Models.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ShowRepository  extends JpaRepository<Show,Long> {
    List<Show> getShowsByMovieId(Long movieId);
    List<Show> getShowsByStartTime(LocalDate startTime);
    List<Show> getShowsByHallId(Long hallId);
    List<Show> getActiveShowsByMovieId(Long movieId);
}
