package com.util.gymbookingsystem.service;

import com.util.gymbookingsystem.dto.BookingRequestDto;
import com.util.gymbookingsystem.dto.BookingResponseDto;

import java.util.List;

public interface BookingService {
    BookingResponseDto createBooking(BookingRequestDto request, String memberUsername);
    List<BookingResponseDto> getBookingsByMember(String memberUsername);
    List<BookingResponseDto> getBookingsByTrainer(String trainerUsername);
    BookingResponseDto attendBooking(Long bookingId, String trainerUsername);
    List<BookingResponseDto> getAllBookings();
    void deleteBooking(Long bookingId);
}
