package com.movie.booking.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.movie.booking.entity.MovieEntity;
import com.movie.booking.entity.BookingEntity;
import com.movie.booking.repository.MovieRepository;
import com.movie.booking.repository.BookingRepository;

@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepo;

    @Autowired
    private BookingRepository bookingRepo;

    // 🟢 Movie methods
    public MovieEntity addMovie(MovieEntity movie) { return movieRepo.save(movie); }

    public List<MovieEntity> getAllMovies() { return movieRepo.findAll(); }

    public MovieEntity updateMovie(Long id, MovieEntity updated) {
        MovieEntity movie = movieRepo.findById(id).orElse(null);
        if (movie != null) {
            movie.setTitle(updated.getTitle());
            movie.setGenre(updated.getGenre());
            movie.setShowTime(updated.getShowTime());
            movie.setPrice(updated.getPrice());
            return movieRepo.save(movie);
        }
        return null;
    }

    public void deleteMovie(Long id) { movieRepo.deleteById(id); }

    // 🟢 Booking methods
    public BookingEntity bookTicket(BookingEntity booking) {
        return bookingRepo.save(booking);
    }

    public List<BookingEntity> getAllBookings() {
        return bookingRepo.findAll();
    }
}
