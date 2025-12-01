package com.movie.booking.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "movies")
public class MovieEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String genre;
    private String showTime;
    private double price;

    public MovieEntity() {}

    public MovieEntity(String title, String genre, String showTime, double price) {
        this.title = title;
        this.genre = genre;
        this.showTime = showTime;
        this.price = price;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public String getShowTime() { return showTime; }
    public double getPrice() { return price; }

    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setGenre(String genre) { this.genre = genre; }
    public void setShowTime(String showTime) { this.showTime = showTime; }
    public void setPrice(double price) { this.price = price; }
}
