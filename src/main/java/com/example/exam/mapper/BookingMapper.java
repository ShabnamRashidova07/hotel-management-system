package com.example.exam.mapper;

import com.example.exam.dto.BookingRequestDto;
import com.example.exam.dto.BookingResponseDto;
import com.example.exam.entity.BookingEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public abstract class BookingMapper {
    public abstract BookingEntity mapToBookingsEntity(BookingRequestDto bookingRequestDto);
    public abstract BookingResponseDto mapToBookingResponseDto(BookingEntity bookingEntity);
}
