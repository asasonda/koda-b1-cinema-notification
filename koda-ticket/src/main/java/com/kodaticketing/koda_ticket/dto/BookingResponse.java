package com.kodaticketing.koda_ticket.dto;

import java.time.LocalDateTime;

import com.kodaticketing.koda_ticket.models.Booking;
import com.kodaticketing.koda_ticket.models.BookingStatus;

public record BookingResponse(
    Long bookingId,
    BookingStatus status,
    LocalDateTime expiresAt
) {
    public static BookingResponse from(Booking booking){
        return new BookingResponse(
            booking.getId(), 
            booking.getStatus(), 
            booking.getExpiresAt()
        );
    }
}
