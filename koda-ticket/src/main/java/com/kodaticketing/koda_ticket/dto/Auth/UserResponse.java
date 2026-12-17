package com.kodaticketing.koda_ticket.dto.Auth;

import java.util.List;

import com.kodaticketing.koda_ticket.models.AppUser;

public record UserResponse(
    long id,
    String email,
    List<String> roles
) {
    public static UserResponse from(AppUser appUser){
        return new UserResponse(appUser.getId(), appUser.getEmail(), appUser.roleCode());
    }
}
