package com.kodaticketing.koda_ticket.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kodaticketing.koda_ticket.dto.ShowtimeRequest;
import com.kodaticketing.koda_ticket.dto.ShowtimeResponse;
import com.kodaticketing.koda_ticket.services.ShowtimeService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/showtime")
@RequiredArgsConstructor
@Validated
public class ShowtimeController {
    private final ShowtimeService showtimeService;

    @PostMapping
    @PreAuthorize("hasAnyRole('CINEMA_ADMIN', 'SUPER_ADMIN')")
    public ResponseEntity<ShowtimeResponse> create(
        @Valid @RequestBody ShowtimeRequest request
    ) {
        ShowtimeResponse response = showtimeService.create(request);
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(response);
    }
}
