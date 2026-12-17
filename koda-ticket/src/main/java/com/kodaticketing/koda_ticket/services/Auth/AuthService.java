package com.kodaticketing.koda_ticket.services.Auth;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.kodaticketing.koda_ticket.dto.Auth.LoginRequest;
import com.kodaticketing.koda_ticket.dto.Auth.RegisterRequest;
import com.kodaticketing.koda_ticket.dto.Auth.TokenResponse;
import com.kodaticketing.koda_ticket.dto.Auth.UserResponse;
import com.kodaticketing.koda_ticket.security.StorePrincipal;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {
    private final PasswordEncoder passwordEncoder;
    private final AccountService accountService;
    private final AuthenticationManager manager;
    private final TokenService tokenService;

    public UserResponse register(RegisterRequest request){
        var hash = passwordEncoder.encode(request.password());
        return accountService.createCustomer(request.email(), hash);
    }

    public TokenResponse login(LoginRequest request){
        System.out.println("Login email" + request.email());
        log.info("login email" + request.email());

        var attempt = UsernamePasswordAuthenticationToken.unauthenticated(request.email(), request.password());
        var result = manager.authenticate(attempt);

        System.out.println("AUTH" + result.isAuthenticated());
        log.info("auth " + result.isAuthenticated());

        var principal = (StorePrincipal) result.getPrincipal();
        return tokenService.issue(principal);
    }
}
