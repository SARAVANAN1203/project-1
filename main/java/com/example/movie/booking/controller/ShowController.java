package com.example.movie.booking.controller;


import com.example.movie.booking.entity.Show;
import com.example.movie.booking.service.ShowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/shows")
@CrossOrigin
public class ShowController {

    @Autowired
    private ShowService service;

    @PostMapping
    public Show addShow(@RequestBody Show show){
        return service.addShow(show);
    }

    @GetMapping("/movie/{movieId}")
    public List<Show> getShowsByMovie(@PathVariable Long movieId){
        return service.getShowsByMovie(movieId);
    }
}
