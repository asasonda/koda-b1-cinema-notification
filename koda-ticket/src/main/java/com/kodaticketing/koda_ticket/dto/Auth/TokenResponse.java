package com.kodaticketing.koda_ticket.dto.Auth;

public record TokenResponse(
    String accessToken,
    String tokenType,
    long expiresIn
) {
    @Override
    public String toString(){
        return "TokenResponse[disembunyikan]";
    }
}
