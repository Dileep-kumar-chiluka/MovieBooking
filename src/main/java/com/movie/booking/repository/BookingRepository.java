package com.movie.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.movie.booking.entity.BookingEntity;

public interface BookingRepository extends JpaRepository<BookingEntity, Long> {}
