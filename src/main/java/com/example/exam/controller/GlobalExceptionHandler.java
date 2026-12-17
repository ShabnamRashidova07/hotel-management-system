package com.example.exam.controller;

import com.example.exam.enums.ErrorCode;
import com.example.exam.exceptions.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BookingNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public GeneralErrorResponse handleBookingNotFoundException(BookingNotFoundException ex) {
        return new GeneralErrorResponse(ex.getMessage(), ErrorCode.BOOKING_NOT_FOUND);
    }

    @ExceptionHandler(DuplicateBookingException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public GeneralErrorResponse handleDuplicateBookingException(DuplicateBookingException ex) {
        return new GeneralErrorResponse(ex.getMessage(), ErrorCode.DUPLICATE_BOOKING);
    }

    @ExceptionHandler(InvalidBookingException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public GeneralErrorResponse handleInvalidBookingException(InvalidBookingException ex) {
        return new GeneralErrorResponse(ex.getMessage(), ErrorCode.INVALID_BOOKING);
    }

    @ExceptionHandler(InvalidBookingStatusException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public GeneralErrorResponse handleInvalidBookingStatusException(InvalidBookingStatusException ex) {
        return new GeneralErrorResponse(ex.getMessage(), ErrorCode.INVALID_BOOKING_STATUS);
    }

    @ExceptionHandler(InvalidLostAndFoundException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public GeneralErrorResponse handleInvalidLostAndFoundException(InvalidLostAndFoundException ex) {
        return new GeneralErrorResponse(ex.getMessage(), ErrorCode.INVALID_LOST_AND_FOUND);
    }

    @ExceptionHandler(InvalidLostAndFoundStatusException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public GeneralErrorResponse handleInvalidLostAndFoundStatusException(InvalidLostAndFoundStatusException ex) {
        return new GeneralErrorResponse(ex.getMessage(), ErrorCode.INVALID_LOST_AND_FOUND_STATUS);
    }

    @ExceptionHandler(InvalidRoomStatusException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public GeneralErrorResponse handleInvalidRoomStatusException(InvalidRoomStatusException ex) {
        return new GeneralErrorResponse(ex.getMessage(), ErrorCode.INVALID_ROOM_STATUS);
    }

    @ExceptionHandler(ReportNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public GeneralErrorResponse handleReportNotFoundException(ReportNotFoundException ex) {
        return new GeneralErrorResponse(ex.getMessage(), ErrorCode.REPORT_NOT_FOUND);
    }

    @ExceptionHandler(RoomNotAvailableException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public GeneralErrorResponse handleRoomNotAvailableException(RoomNotAvailableException ex) {
        return new GeneralErrorResponse(ex.getMessage(), ErrorCode.ROOM_NOT_AVAILABLE);
    }

    @ExceptionHandler(RoomNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public GeneralErrorResponse handleRoomNotFoundException(RoomNotFoundException ex) {
        return new GeneralErrorResponse(ex.getMessage(), ErrorCode.ROOM_NOT_FOUND);
    }
}
