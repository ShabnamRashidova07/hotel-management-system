package com.example.exam.dto;

import com.example.exam.enums.BookingStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class BookingResponseDto {
    private Long bookingId;
    private String customerFirstName;
    private String customerLastName;
    private String customerEmail;
    private String customerPhone;
    private Long roomId;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private Long numberOfGuests;
    private BookingStatus bookingStatus;
}
