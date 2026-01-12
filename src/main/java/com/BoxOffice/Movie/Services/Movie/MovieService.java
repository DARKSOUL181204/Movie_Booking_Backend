package com.BoxOffice.Movie.Services.Movie;

import com.BoxOffice.Movie.Exceptions.AlreadyExistException;
import com.BoxOffice.Movie.Exceptions.ResourceNotFoundException;
import com.BoxOffice.Movie.Models.Movie;
import com.BoxOffice.Movie.Models.Show;
import com.BoxOffice.Movie.Repository.MovieRepository;
import com.BoxOffice.Movie.Requests.Movie.CreateMovieRequest;
import com.BoxOffice.Movie.Requests.Movie.UpdateMovieRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class MovieService implements IMovieService{

    private final MovieRepository movieRepository;

    @Override
    public Movie createMovie(CreateMovieRequest request) {
        // check title and genre empty or not
        if(request.getTitle().isEmpty()){
            throw new AlreadyExistException(" Invalid input ");
        }
        if(request.getGenre().isEmpty()){
            throw new AlreadyExistException(" Invalid input ");
        }

        // check if movie already exist
        if(movieRepository.existsByTitle(request.getTitle())){
            throw new AlreadyExistException("Movie already exist");
        }



        // create new if all things are good
        Movie movie = new Movie();
        movie.setTitle(request.getTitle());
        movie.setGenre(request.getGenre());
        movieRepository.save(movie);
        return movie;
    }

    @Override
    public Movie updateMovie(UpdateMovieRequest request, Long id) {
        // check if user exist ??
        Movie movie = movieRepository
                .findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("User not found can not update "));

        // check the req
        if (request.getTitle() != null && ! request.getTitle().isEmpty()){
            if(!movie.getTitle().equalsIgnoreCase(request.getTitle())){
                if (movieRepository.existsByTitle(request.getTitle())) {
                    throw new AlreadyExistException("Movie with title '" + request.getTitle() + "' already exists!");
                }
                movie.setTitle(request.getTitle());
            }
        }
        if( request.getGenre() != null && ! request.getGenre().isEmpty()){
            movie.setGenre(request.getGenre());
        }
        // update and save
        movieRepository.save(movie);
        return movie;
    }

    @Override
    public void deleteMovieById(Long id) {
        Movie movie = getMovieById(id);
        if(!movie.getShows().isEmpty()){
            throw new AlreadyExistException
                    ("Show for movie : " + movie + " Already exist !! can not be deleted" );
        }
        movieRepository.delete(movie);
    }

    @Override
    public Movie getMovieById(Long id) {
        return movieRepository
                .findById(id)
                .orElseThrow(
                        ()-> new ResourceNotFoundException("Movie Does not exist !!"));
    }

    @Override
    public Movie getMovieByExactTitle(String title) {
        Movie movie =  movieRepository.findMovieByExactTitle(title);
        if(movie == null){
            throw new ResourceNotFoundException("Movie title does not exist !!");
        }
        return movie;
    }

    @Override
    public List<Movie> getMovieByKeyword(String keyword) {
        List<Movie> movies =  movieRepository.findByTitleContainingIgnoreCase(keyword);
        if(movies == null || movies.isEmpty()){
            throw new ResourceNotFoundException("Movie keyword Does not match any Movie");
        }
        return movies;
    }

    @Override
    public List<Movie> getMoviesByGenre(String genre) {
        List<Movie> movies = movieRepository.getMoviesByGenre(genre);
        if(movies.isEmpty()){
            throw new ResourceNotFoundException("Movie Genre does not exist !!");
        }
        return movies;

    }

    @Override
    public List<Show> getShowTimeByMovieId(Long id) {
        Movie movie = getMovieById(id);
        List<Show> shows = movie.getShows();
        if(shows.isEmpty()){
            throw new ResourceNotFoundException("No Shows available !!");
        }
        return shows;

    }
}
