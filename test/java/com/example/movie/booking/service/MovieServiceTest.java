package com.example.movie.booking.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MovieServiceTest {
    @Test
    void testMovieName(){
        String movie = "Jananayagan";
        assertEquals("Jananayagan",movie);
    }
}
