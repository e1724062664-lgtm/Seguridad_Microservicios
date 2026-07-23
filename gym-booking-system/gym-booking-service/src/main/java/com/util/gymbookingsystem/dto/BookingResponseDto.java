package com.util.gymbookingsystem.dto;

import com.util.gymbookingsystem.model.BookingStatus;

import java.time.LocalDateTime;

public record BookingResponseDto(
        Long id,
        String memberUsername,
        String trainerUsername,
        String className,
        LocalDateTime classDate,
        BookingStatus status
){}
