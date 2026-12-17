package com.example.exam.controller;

import com.example.exam.dto.BookingRequestDto;
import com.example.exam.dto.BookingResponseDto;
import com.example.exam.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {
    private final BookingService bookingService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookingResponseDto addBooking(@RequestBody BookingRequestDto bookingRequestDto) {
        return bookingService.createBooking(bookingRequestDto);
    }

    @GetMapping("/{bookingId}")
    public BookingResponseDto getBookingById(@PathVariable Long bookingId) {
        return bookingService.getBookingById(bookingId);
    }

    @GetMapping
    public List<BookingResponseDto> getAllBookings() {
        return bookingService.getAllBookings();
    }

    @PatchMapping("/{bookingId}/cancel")
    public BookingResponseDto cancelBooking(@PathVariable Long bookingId) {
        return bookingService.cancelBooking(bookingId);
    }

    @PatchMapping("/{bookingId}/check-in")
    public BookingResponseDto checkIn(@PathVariable Long bookingId) {
        return bookingService.checkIn(bookingId);
    }

    @PatchMapping("/{bookingId}/check-out")
    public BookingResponseDto checkOut(@PathVariable Long bookingId) {
        return bookingService.checkOut(bookingId);
    }
}






