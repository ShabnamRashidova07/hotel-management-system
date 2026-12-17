package com.example.exam.service;

import com.example.exam.dto.BookingRequestDto;
import com.example.exam.dto.BookingResponseDto;
import com.example.exam.entity.BookingEntity;
import com.example.exam.entity.RoomEntity;
import com.example.exam.enums.BookingStatus;
import com.example.exam.enums.RoomStatus;
import com.example.exam.exceptions.*;
import com.example.exam.mapper.BookingMapper;
import com.example.exam.repository.BookingsRepository;
import com.example.exam.repository.RoomsRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {
    private final BookingsRepository bookingsRepository;
    private final RoomsRepository roomsRepository;
    private final BookingMapper bookingMapper;

    @Transactional
    public BookingResponseDto createBooking(BookingRequestDto bookingRequestDto) {

        RoomEntity roomEntity = roomsRepository.findById(bookingRequestDto.getRoomId())
                .orElseThrow(() ->
                        new RoomNotFoundException("Room not found"));

        if (roomEntity.getRoomStatus() != RoomStatus.AVAILABLE) {
            throw new RoomNotAvailableException("Room is not available");
        }

        if (bookingRequestDto.getNumberOfGuests() > roomEntity.getCapacity()) {
            throw new InvalidBookingException(
                    "Number of guests exceeds room capacity");
        }

        if (!bookingRequestDto.getCheckInDate().isBefore(bookingRequestDto.getCheckOutDate())) {
            throw new InvalidBookingException(
                    "Check in date must be before check-out date");
        }

        if (bookingRequestDto.getCheckInDate().isBefore(LocalDate.now())) {
            throw new InvalidBookingException(
                    "Check in date cannot be in the past");
        }

        boolean overlapping = bookingsRepository.findAll().stream()
                .anyMatch(booking ->
                                booking.getRoomId().equals(bookingRequestDto.getRoomId())
                                &&
                                booking.getBookingStatus() != BookingStatus.CANCELLED
                                &&
                                booking.getBookingStatus() != BookingStatus.CHECKED_OUT
                                &&
                                booking.getCheckInDate().isBefore(bookingRequestDto.getCheckOutDate())
                                &&
                                booking.getCheckOutDate().isAfter(bookingRequestDto.getCheckInDate())
                );

        if (overlapping) {
            throw new DuplicateBookingException("Room already booked");
        }

        BookingEntity bookingEntity = bookingMapper.mapToBookingsEntity(bookingRequestDto);

        bookingEntity.setRoomId(bookingRequestDto.getRoomId());
        bookingEntity.setBookingStatus(BookingStatus.BOOKED);

        BookingEntity savedBooking = bookingsRepository.save(bookingEntity);

        return bookingMapper.mapToBookingResponseDto(savedBooking);
    }

    @Transactional
    public BookingResponseDto getBookingById(Long id) {

        BookingEntity bookingEntity = bookingsRepository.findById(id)
                .orElseThrow(() -> new BookingNotFoundException("Booking not found"));

        return bookingMapper.mapToBookingResponseDto(bookingEntity);
    }

    @Transactional
    public List<BookingResponseDto> getAllBookings() {

        return bookingsRepository.findAll()
                .stream()
                .map(bookingMapper::mapToBookingResponseDto)
                .toList();
    }

    @Transactional
    public BookingResponseDto cancelBooking(Long id) {

        BookingEntity bookingEntity = findBooking(id);

        if (bookingEntity.getBookingStatus() == BookingStatus.CANCELLED ||
                bookingEntity.getBookingStatus() == BookingStatus.CHECKED_OUT) {

            throw new InvalidBookingStatusException(
                    "Booking cannot be cancelled");
        }

        bookingEntity.setBookingStatus(BookingStatus.CANCELLED);

        Long roomId = bookingEntity.getRoomId();

        RoomEntity roomEntity = roomsRepository.findById(roomId)
                .orElseThrow(() -> new RoomNotFoundException("Room not found"));

        if (roomEntity.getRoomStatus() != RoomStatus.MAINTENANCE) {
            roomEntity.setRoomStatus(RoomStatus.AVAILABLE);
        }

        return bookingMapper.mapToBookingResponseDto(bookingEntity);
    }

    @Transactional
    public BookingResponseDto checkIn(Long id) {

        BookingEntity bookingEntity = findBooking(id);

        if (bookingEntity.getBookingStatus() != BookingStatus.BOOKED) {
            throw new InvalidBookingStatusException(
                    "Only booked bookings can be checked in");
        }

        if (LocalDate.now().isBefore(bookingEntity.getCheckInDate())) {
            throw new InvalidBookingException(
                    "Cannot check in before check-in date");
        }

        RoomEntity roomEntity = roomsRepository.findById(bookingEntity.getRoomId())
                .orElseThrow(() ->
                        new RoomNotFoundException("Room not found"));

        if (roomEntity.getRoomStatus() != RoomStatus.AVAILABLE) {
            throw new RoomNotAvailableException(
                    "Room is not available for check-in");
        }

        bookingEntity.setBookingStatus(BookingStatus.CHECKED_IN);
        roomEntity.setRoomStatus(RoomStatus.OCCUPIED);

        return bookingMapper.mapToBookingResponseDto(bookingEntity);
    }

    @Transactional
    public BookingResponseDto checkOut(Long id) {

        BookingEntity bookingEntity = findBooking(id);

        if (bookingEntity.getBookingStatus() != BookingStatus.CHECKED_IN) {
            throw new InvalidBookingStatusException(
                    "Only checked in bookings can be checked out");
        }

        RoomEntity roomEntity = roomsRepository.findById(bookingEntity.getRoomId())
                .orElseThrow(() ->
                        new RoomNotFoundException("Room not found"));

        bookingEntity.setBookingStatus(BookingStatus.CHECKED_OUT);

        if (roomEntity.getRoomStatus() != RoomStatus.MAINTENANCE) {
            roomEntity.setRoomStatus(RoomStatus.AVAILABLE);
        }

        return bookingMapper.mapToBookingResponseDto(bookingEntity);
    }

    @Transactional
    public List<BookingResponseDto> filterBookings(
            String customerEmail,
            String customerFirstName,
            String customerLastName,
            Long roomId,
            BookingStatus bookingStatus,
            LocalDate checkInDate,
            LocalDate checkOutDate) {

        return bookingsRepository.findAll()
                .stream()

                .filter(booking -> customerEmail == null ||
                        booking.getCustomerEmail().equalsIgnoreCase(customerEmail))

                .filter(booking -> customerFirstName == null ||
                        booking.getCustomerFirstName().equalsIgnoreCase(customerFirstName))

                .filter(booking -> customerLastName == null ||
                        booking.getCustomerLastName().equalsIgnoreCase(customerLastName))

                .filter(booking -> roomId == null ||
                        booking.getRoomId().equals(roomId))

                .filter(booking -> bookingStatus == null ||
                        booking.getBookingStatus() == bookingStatus)

                .filter(booking -> checkInDate == null ||
                        booking.getCheckInDate().equals(checkInDate))

                .filter(booking -> checkOutDate == null ||
                        booking.getCheckOutDate().equals(checkOutDate))

                .map(bookingMapper::mapToBookingResponseDto)
                .toList();
    }

    private BookingEntity findBooking(Long id) {

        return bookingsRepository.findById(id)
                .orElseThrow(() ->
                        new BookingNotFoundException("Booking not found"));
    }
}

