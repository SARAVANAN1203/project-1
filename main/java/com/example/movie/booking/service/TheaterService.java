package com.example.movie.booking.service;

import com.example.movie.booking.entity.Theater;
import com.example.movie.booking.repository.TheaterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TheaterService {

    @Autowired
    private TheaterRepository repo;

    public Theater addTheater(Theater theater){
        return repo.save(theater);
    }

    public List<Theater> getAllTheaters(){
        return repo.findAll();
    }
}
