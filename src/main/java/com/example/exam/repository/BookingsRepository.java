package com.example.exam.repository;

import com.example.exam.entity.BookingEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingsRepository extends JpaRepository<BookingEntity, Long> {
}
