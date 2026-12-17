package com.example.exam.repository;

import com.example.exam.entity.BookingEntity;
import com.example.exam.enums.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface BookingsRepository extends JpaRepository<BookingEntity, Long> {
    BookingEntity findByCustomerEmail(String customerEmail);
    List<BookingEntity> findByCustomerFirstName(String customerFirstName);
    List<BookingEntity> findByCustomerLastName(String customerLastName);
    BookingEntity findByRoomId(Long roomId);
    List<BookingEntity> findByBookingStatus(BookingStatus bookingStatus);
    List<BookingEntity> findByCheckInDate(LocalDate checkInDate);
    List<BookingEntity> findByCheckOutDate(LocalDate checkOutDate);
}
