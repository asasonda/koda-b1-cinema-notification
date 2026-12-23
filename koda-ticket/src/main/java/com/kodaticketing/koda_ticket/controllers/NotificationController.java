package com.kodaticketing.koda_ticket.controllers;

import org.springframework.context.annotation.Profile;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kodaticketing.koda_ticket.client.BookingNotificationClient;
import com.kodaticketing.koda_ticket.dto.BookingNotificationResponse;
import com.kodaticketing.koda_ticket.dto.NotificationRequest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@Profile("dev")
@RestController
@RequestMapping("/api/v1/notifications")
@RequiredArgsConstructor
public class NotificationController {
    private final BookingNotificationClient client;

    @GetMapping("/{eventId}")
    @PreAuthorize("hasRole('CUSTOMER')")
    public BookingNotificationResponse status(@PathVariable("eventId") @Pattern(regexp = "EVT-[A-Z0-9]{1,48}") String eventId) {
        return client.getStatus(eventId);
    }

    @PostMapping
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<Void> send(@Valid @RequestBody NotificationRequest body) {
        client.send(body);
        return ResponseEntity.accepted().build();
    }
}
