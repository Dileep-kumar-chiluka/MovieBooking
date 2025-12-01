package com.movie.booking.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "bookings")
public class BookingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;
    private int seatCount;
    private Long movieId; // reference to the movie booked

    public BookingEntity() {}

    public BookingEntity(String customerName, int seatCount, Long movieId) {
        this.customerName = customerName;
        this.seatCount = seatCount;
        this.movieId = movieId;
    }

    public Long getId() { return id; }
    public String getCustomerName() { return customerName; }
    public int getSeatCount() { return seatCount; }
    public Long getMovieId() { return movieId; }

    public void setId(Long id) { this.id = id; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public void setSeatCount(int seatCount) { this.seatCount = seatCount; }
    public void setMovieId(Long movieId) { this.movieId = movieId; }
}
