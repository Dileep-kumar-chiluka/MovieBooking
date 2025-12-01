package com.movie.booking.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.movie.booking.entity.MovieEntity;
import com.movie.booking.entity.BookingEntity;
import com.movie.booking.service.MovieService;

@RestController
@RequestMapping("/api/movies")
@CrossOrigin(origins = "http://localhost:3000")
public class MovieController {

    @Autowired
    private MovieService service;

    // Movies
    @PostMapping("/add")
    public MovieEntity addMovie(@RequestBody MovieEntity movie) {
        return service.addMovie(movie);
    }

    @GetMapping("/all")
    public List<MovieEntity> getAllMovies() {
        return service.getAllMovies();
    }

    @PutMapping("/update/{id}")
    public MovieEntity updateMovie(@PathVariable Long id, @RequestBody MovieEntity movie) {
        return service.updateMovie(id, movie);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteMovie(@PathVariable Long id) {
        service.deleteMovie(id);
        return "Movie deleted successfully with ID: " + id;
    }

    // Bookings
    @PostMapping("/book")
    public BookingEntity bookTicket(@RequestBody BookingEntity booking) {
        return service.bookTicket(booking);
    }

    @GetMapping("/bookings")
    public List<BookingEntity> getAllBookings() {
        return service.getAllBookings();
    }
}
