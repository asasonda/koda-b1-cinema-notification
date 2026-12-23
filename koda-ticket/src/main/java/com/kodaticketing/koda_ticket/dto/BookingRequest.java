package com.kodaticketing.koda_ticket.dto;

import java.util.List;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record BookingRequest(
    @NotNull
    @Positive
    Long showtimeId,

    @NotEmpty
    List<Long> showtimeSeatIds
) {
    
}
