package com.example.movie.booking.controller;

import com.example.movie.booking.entity.Movie;
import com.example.movie.booking.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
@CrossOrigin
public class MovieController {

    @Autowired
    private MovieService service;

    @PostMapping
    public Movie addMovie(@RequestBody Movie movie){
        return service.addMovie(movie);
    }

    @GetMapping
    public List<Movie> getAllMovies(){
        return service.getAllMovies();
    }

    @DeleteMapping("{/id}")
    public String deleteMovie(@PathVariable Long id){
        service.deleteMovie(id);
        return "Movie Deleted";
    }
}
