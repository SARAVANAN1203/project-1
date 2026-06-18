package com.example.movie.booking.dto;

import lombok.Data;

@Data
public class ShowDto {
    private Long id;
    private Long movieId;
    private Long theaterId;
    private String showTime;
}
