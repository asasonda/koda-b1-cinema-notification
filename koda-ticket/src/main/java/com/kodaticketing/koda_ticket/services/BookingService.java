package com.kodaticketing.koda_ticket.services;

import java.time.LocalDateTime;
import java.util.HashSet;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.kodaticketing.koda_ticket.dto.BookingRequest;
import com.kodaticketing.koda_ticket.models.AppUser;
import com.kodaticketing.koda_ticket.models.Booking;
import com.kodaticketing.koda_ticket.models.ShowtimeSeatStatus;
import com.kodaticketing.koda_ticket.repositories.AppUserRepository;
import com.kodaticketing.koda_ticket.repositories.BookingRespository;
import com.kodaticketing.koda_ticket.repositories.ShowtimeSeatRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookingService {
    private final BookingRespository bookingRespository;
    private final ShowtimeSeatRepository showtimeSeatRepository;
    private final AppUserRepository appUserRepository;

    @Transactional
    public Booking createBooking(BookingRequest request){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Long customerId = Long.valueOf(authentication.getName());

        AppUser customer = appUserRepository.findByIdAndEnableTrue(customerId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "customer tidak ditemukan"));

        if(new HashSet<>(request.showtimeSeatIds()).size() != request.showtimeSeatIds().size()){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Kursi tidak boleh dipilih lebih dari 1x");
        }

        LocalDateTime now = LocalDateTime.now();
        Booking booking = new Booking(
            customer,
            now,
            now.plusMinutes(10)
        );

        for(Long seatId : request.showtimeSeatIds()){
            int updated = showtimeSeatRepository.updateStatusIfAvailable(
                seatId, 
                request.showtimeId(), 
                ShowtimeSeatStatus.AVAILABLE, 
                ShowtimeSeatStatus.HELD
            );

            if(updated == 0){
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Kursi dengan Id "+ seatId + " tidak tersedia"); 
            }

            booking.addItem(
                showtimeSeatRepository.getReferenceById(seatId)
            );
        }
        Booking savedBooking = bookingRespository.save(booking);
        return savedBooking;
    }

    
}
