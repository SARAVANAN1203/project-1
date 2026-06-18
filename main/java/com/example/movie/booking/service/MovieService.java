package com.example.movie.booking.service;

import com.example.movie.booking.entity.Movie;
import com.example.movie.booking.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {

    @Autowired
    private MovieRepository repo;

    public Movie addMovie(Movie movie){
        return repo.save(movie);
    }

    public List<Movie> getAllMovies(){

        return repo.findAll();
    }

    public void deleteMovie(Long id){
        repo.deleteById(id);
    }

}
