package com.kodaticketing.koda_ticket.dto;

import jakarta.validation.constraints.NotBlank;

public record NotificationRequest (
    @NotBlank
    String eventId,

    @NotBlank
    String recipientRef,

    @NotBlank
    String template
){}
