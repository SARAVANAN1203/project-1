package com.example.movie.booking.service;

import com.example.movie.booking.entity.Seat;
import com.example.movie.booking.repository.SeatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SeatService {

    @Autowired
    private SeatRepository repo;

    public List<Seat> getSeats(Long showId){
        return repo.findByShowId(showId);
    }

    public List<Seat> getAvailableSeats(Long showId){
        return repo.findByShowIdAndBookedFalse(showId);
    }
}
