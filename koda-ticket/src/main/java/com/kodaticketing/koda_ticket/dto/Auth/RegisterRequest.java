package com.kodaticketing.koda_ticket.dto.Auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RegisterRequest (
    @NotNull
    @Email
    @Size(max = 200)
    String email,

    @NotBlank
    @Size(min = 15, max = 128)
    String password
) {
    @Override
    public String toString(){
        return "RegisterRequest[disembunyikan]";
    }
}
