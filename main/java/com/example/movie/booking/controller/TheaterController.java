package com.example.movie.booking.controller;

import com.example.movie.booking.entity.Theater;
import com.example.movie.booking.service.TheaterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/theaters")
@CrossOrigin
public class TheaterController {

    @Autowired
    private TheaterService service;

    @PostMapping
    public Theater addTheater(@RequestBody Theater theater){
        return service.addTheater(theater);
    }

    @GetMapping
    public List<Theater> getAllTheaters(){
        return service.getAllTheaters();
    }
}
