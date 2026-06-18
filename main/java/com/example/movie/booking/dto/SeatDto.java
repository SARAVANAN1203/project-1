package com.example.movie.booking.dto;

import lombok.Data;

@Data
public class SeatDto {

    private Long id;
    private String seatNumber;
    private boolean booked;
}
