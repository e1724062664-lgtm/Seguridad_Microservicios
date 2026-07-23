package com.util.gymbookingsystem.service.impl;

import com.util.gymbookingsystem.dto.BookingRequestDto;
import com.util.gymbookingsystem.dto.BookingResponseDto;
import com.util.gymbookingsystem.model.BookingStatus;
import com.util.gymbookingsystem.model.ClassBooking;
import com.util.gymbookingsystem.repository.ClassBookingRepository;
import com.util.gymbookingsystem.service.BookingService;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class BookingServiceImplement implements BookingService {
    private ClassBookingRepository bookingRepository;

    public BookingServiceImplement(ClassBookingRepository bookingRepository){
        this.bookingRepository = bookingRepository;
    }

    @Override
    @Transactional
    public BookingResponseDto createBooking(BookingRequestDto request, String memberUsername){
        ClassBooking booking = new ClassBooking();
        booking.setMemberUsername(memberUsername);
        booking.setTrainerUsername(request.trainerUsername());
        booking.setClassName(request.className());
        booking.setClassDate(request.classDate());
        booking.setStatus(BookingStatus.RESERVED);

        ClassBooking saved = bookingRepository.save(booking);
        return toResponseDto(saved);
    }

    @Override
    @Transactional
    public List<BookingResponseDto> getBookingsByMember(String memberUsername){
        return bookingRepository.findByMemberUsername(memberUsername)
                .stream()
                .map(this::toResponseDto)
                .toList();
    }

    @Override
    @Transactional
    public List<BookingResponseDto> getBookingsByTrainer(String trainerUsername){
        return bookingRepository.findByTrainerUsername(trainerUsername)
                .stream()
                .map(this::toResponseDto)
                .toList();
    }

    @Override
    @Transactional
    public BookingResponseDto attendBooking(Long bookingId, String trainerUsername){
        ClassBooking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new NoSuchElementException("No se encontro la reserva con id " + bookingId));

        if(!booking.getTrainerUsername().equals(trainerUsername))
            throw new AccessDeniedException("El entrenador " + trainerUsername + " no puede modificar reservas de otro entrenador");

        if(booking.getStatus() != BookingStatus.RESERVED)
            throw new IllegalStateException("Solo se puede marcar asistencia en reservas en estado RESERVED. Estado actual: " + booking.getStatus());

        booking.setStatus(BookingStatus.ATTENDED);
        ClassBooking updated = bookingRepository.save(booking);
        return toResponseDto(updated);
    }

    @Override
    @Transactional
    public List<BookingResponseDto> getAllBookings(){
        return bookingRepository.findAll()
                .stream()
                .map(this::toResponseDto)
                .toList();
    }

    @Override
    @Transactional
    public void deleteBooking(Long bookingId){
        if(!bookingRepository.existsById(bookingId)){
            throw new NoSuchElementException("No se encontro la reserva con id: " + bookingId);
        }
        bookingRepository.deleteById(bookingId);
    }

    private BookingResponseDto toResponseDto(ClassBooking booking){
        return new BookingResponseDto(
                booking.getId(),
                booking.getMemberUsername(),
                booking.getTrainerUsername(),
                booking.getClassName(),
                booking.getClassDate(),
                booking.getStatus()
        );
    }
}
