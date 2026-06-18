package com.example.movie.booking.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="movies")
public class Movie {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)

    private Long id;
    private String title;
    private String genre;
}
