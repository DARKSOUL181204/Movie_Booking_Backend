package com.BoxOffice.Movie.Repository;

import com.BoxOffice.Movie.Models.Movie;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovieRepository extends JpaRepository<Movie,Long> {

    Movie findMovieByExactTitle(String title);
    List<Movie> findByTitleContainingIgnoreCase(String keyword);
    List<Movie> getMoviesByGenre(String genre);

    boolean existsByTitle(@NonNull String title);
}