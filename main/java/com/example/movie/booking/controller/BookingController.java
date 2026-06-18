package com.example.movie.booking.controller;

import com.example.movie.booking.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/booking")
@CrossOrigin
public class BookingController {

    @Autowired
    private BookingService service;

    @PostMapping("/{userId}/{showId}")
    public String bookSeats(@PathVariable Long userId, @PathVariable Long showId, @RequestBody List<Long> seatIds){
        return service.bookSeats(userId,showId,seatIds);
    }
}
