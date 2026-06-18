package com.example.movie.booking.repository;

import com.example.movie.booking.entity.Seat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SeatRepository extends JpaRepository<Seat, Long> {

    List<Seat> findByShowId(Long showId);
    List<Seat> findByShowIdAndBookedFalse(Long showId);
}
