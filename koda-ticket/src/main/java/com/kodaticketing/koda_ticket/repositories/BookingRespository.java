package com.kodaticketing.koda_ticket.repositories;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kodaticketing.koda_ticket.models.Booking;
import com.kodaticketing.koda_ticket.models.BookingStatus;

public interface BookingRespository extends JpaRepository<Booking, Long> {
    List<Booking> findAllByStatusAndExpiresAtLessThanEqual(
        BookingStatus status,
        LocalDateTime expiresAt
    );
}
