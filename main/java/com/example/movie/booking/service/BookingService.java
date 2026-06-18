package com.example.movie.booking.service;

import com.example.movie.booking.entity.Booking;
import com.example.movie.booking.entity.Seat;
import com.example.movie.booking.entity.Show;
import com.example.movie.booking.entity.User;
import com.example.movie.booking.repository.BookingRepository;
import com.example.movie.booking.repository.SeatRepository;
import com.example.movie.booking.repository.ShowRepository;
import com.example.movie.booking.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepo;

    @Autowired
    private SeatRepository seatRepo;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private ShowRepository showRepo;

    public String bookSeats(Long userId, Long showId, List<Long>seatIds){
        User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

        Show show= showRepo.findById(showId).orElseThrow(() -> new RuntimeException("Show not found"));

        List<Seat> seats = seatRepo.findAllById(seatIds);

        for (Seat seat : seats){
            if(seat.isBooked()){
                return "Seat already booked";
            }
        }

        for (Seat seat : seats){
            seat.setBooked(true);
        }
        seatRepo.saveAll(seats);

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setShow(show);
        booking.setSeats(seats);
        booking.setStatus("CONFIRMED");

        booking.setBookingTime(LocalDateTime.now());

        booking.setTotalPrice(seats.size() * 150);

        bookingRepo.save(booking);

        return "Booking Successful!";
    }
}
