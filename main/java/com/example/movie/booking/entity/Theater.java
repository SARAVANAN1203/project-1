package com.example.movie.booking.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="theaters")
public class Theater {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String location;
}
