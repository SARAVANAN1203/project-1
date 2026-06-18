package com.example.movie.booking.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BookingResponseDto {

    private String message;
    private double totalPrice;
    private String status;
}
