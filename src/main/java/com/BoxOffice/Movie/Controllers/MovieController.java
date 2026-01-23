package com.BoxOffice.Movie.Controllers;


import com.BoxOffice.Movie.Models.Movie;
import com.BoxOffice.Movie.Models.Show;
import com.BoxOffice.Movie.Requests.Movie.CreateMovieRequest;
import com.BoxOffice.Movie.Requests.Movie.UpdateMovieRequest;
import com.BoxOffice.Movie.Response.ApiResponse;
import com.BoxOffice.Movie.Services.Movie.IMovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/movie")
public class MovieController {


    private final IMovieService movieService;


    @PostMapping("/create")
    public ResponseEntity<ApiResponse>  createMovie(@RequestBody CreateMovieRequest request){
        Movie movie = movieService.createMovie(request);
        return ResponseEntity.ok(new ApiResponse("Movie  found successfully", movie));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse> updateMovie(@RequestBody UpdateMovieRequest request,@PathVariable Long id){
        Movie movie = movieService.updateMovie(request,id);
        return ResponseEntity.ok(new ApiResponse("Movie  Updated successfully", movie));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse> deleteMovieById(@PathVariable Long id){
        movieService.deleteMovieById(id);
        return ResponseEntity.ok(new ApiResponse("Movie  Deleted successfully", null));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getMovieById(@PathVariable Long id){
        Movie movie = movieService.getMovieById(id);
        return ResponseEntity.ok(new ApiResponse("Movie  found successfully", movie));
    }

    @GetMapping("/title")
    public ResponseEntity<ApiResponse>  getMovieByTitle(@RequestParam String title){
        Movie movie = movieService.getMovieByTitle(title);
        return ResponseEntity.ok(new ApiResponse("Movie found successfully", movie));
    }

    @GetMapping("/keyword")
    public ResponseEntity<ApiResponse>  getMovieByKeyword(@RequestParam String keyword){
        List<Movie> movies = movieService.getMovieByKeyword(keyword);
        return ResponseEntity.ok(new ApiResponse("Movie found successfully", movies));
    }

    @GetMapping("/genre")
    public ResponseEntity<ApiResponse> getMoviesByGenre(@RequestParam String genre){
        List<Movie> movies = movieService.getMoviesByGenre(genre);
        return ResponseEntity.ok(new ApiResponse("Movie found successfully", movies));
    }

    @GetMapping("getShows/{id}")
    public ResponseEntity<ApiResponse>  getShowTimeByMovieId(@PathVariable Long id){
        List<Show> movies = movieService.getShowTimeByMovieId(id);
        return ResponseEntity.ok(new ApiResponse("Movie found successfully", movies));
    }

}
