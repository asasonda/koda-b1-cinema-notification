package com.kodaticketing.koda_ticket.controllers;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.kodaticketing.koda_ticket.dto.SeatRequest;
import com.kodaticketing.koda_ticket.dto.SeatResponse;
import com.kodaticketing.koda_ticket.services.SeatService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/seat")
@RequiredArgsConstructor
public class SeatController {

    private final SeatService seatService;

    @GetMapping
    public List<SeatResponse> findAll() {
        return seatService.getAll();
    }

    @GetMapping("/{id}")
    public SeatResponse findById(@PathVariable Long id) {
        return seatService.findById(id);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('CINEMA_ADMIN', 'SUPER_ADMIN')")
    @ResponseStatus(HttpStatus.CREATED)
    public SeatResponse create(@Valid @RequestBody SeatRequest request) {
        return seatService.create(request);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('CINEMA_ADMIN', 'SUPER_ADMIN')")
    public SeatResponse update(
            @PathVariable Long id,
            @Valid @RequestBody SeatRequest request) {
        return seatService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('CINEMA_ADMIN', 'SUPER_ADMIN')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        seatService.delete(id);
    }
}