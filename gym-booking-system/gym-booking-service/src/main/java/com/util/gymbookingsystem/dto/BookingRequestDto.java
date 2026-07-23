package com.util.gymbookingsystem.dto;

import java.time.LocalDateTime;

public record BookingRequestDto(
    String trainerUsername,
    String className,
    LocalDateTime classDate
){}
