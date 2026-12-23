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

import com.kodaticketing.koda_ticket.dto.CinemaRequest;
import com.kodaticketing.koda_ticket.dto.CinemaResponse;
import com.kodaticketing.koda_ticket.services.CinemaService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/cinema")
@RequiredArgsConstructor
public class CinemaController {
    private final CinemaService cinemaService;

    @GetMapping
    public List<CinemaResponse> findAll() {
        return cinemaService.getAll();
    }

    @GetMapping("/{id}")
    public CinemaResponse findById(@PathVariable Long id) {
        return cinemaService.findById(id);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('CINEMA_ADMIN', 'SUPER_ADMIN')")
    @ResponseStatus(HttpStatus.CREATED)
    public CinemaResponse create(
            @Valid @RequestBody CinemaRequest request) {
        return cinemaService.create(request);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('CINEMA_ADMIN', 'SUPER_ADMIN')")
    public CinemaResponse update(
            @PathVariable Long id,
            @Valid @RequestBody CinemaRequest request) {
        return cinemaService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('CINEMA_ADMIN', 'SUPER_ADMIN')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        cinemaService.delete(id);
    }
}
