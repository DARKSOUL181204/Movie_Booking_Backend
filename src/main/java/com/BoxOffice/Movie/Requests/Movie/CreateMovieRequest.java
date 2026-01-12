package com.BoxOffice.Movie.Requests.Movie;


import lombok.Data;
import lombok.NonNull;

@Data
public class CreateMovieRequest {
    @NonNull
    private String title;
    @NonNull
    private String genre;
}
