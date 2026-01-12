package com.BoxOffice.Movie.Requests.Movie;


import lombok.Data;

@Data
public class UpdateMovieRequest {
    private String title;
    private String genre;
}
