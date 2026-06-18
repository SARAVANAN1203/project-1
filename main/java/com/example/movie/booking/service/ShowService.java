package com.example.movie.booking.service;

import com.example.movie.booking.entity.Show;
import com.example.movie.booking.repository.ShowRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShowService {

    @Autowired
    private ShowRepository repo;

    public Show addShow(Show show){
        return repo.save(show);
    }

    public List<Show> getShowsByMovie(Long movieId){
      return repo.findByMovieId(movieId);
    }
}
