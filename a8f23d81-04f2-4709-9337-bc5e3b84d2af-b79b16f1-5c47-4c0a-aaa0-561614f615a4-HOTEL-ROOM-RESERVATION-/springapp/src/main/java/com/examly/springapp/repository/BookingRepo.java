package com.examly.springapp.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.examly.springapp.model.Booking;

@Repository
public interface BookingRepo extends JpaRepository<Booking, Long> {
}
