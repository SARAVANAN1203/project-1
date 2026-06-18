package com.example.movie.booking.controller;

import com.example.movie.booking.entity.Seat;
import com.example.movie.booking.service.SeatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/seats")
@CrossOrigin
public class SeatController {

    @Autowired
    private SeatService service;

    @GetMapping("/{showId}")
    public List<Seat> getSeats(@PathVariable Long showId){
        return service.getSeats(showId);
    }

    @GetMapping("/available/{showId}")
    public List<Seat> getAvailableSeats(@PathVariable Long showId){
        return service.getAvailableSeats(showId);
    }
}
