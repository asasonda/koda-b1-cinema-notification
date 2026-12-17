package com.kodaticketing.koda_ticket.services.Auth;

import java.util.Locale;
import java.util.Optional;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kodaticketing.koda_ticket.dto.Auth.UserResponse;
import com.kodaticketing.koda_ticket.models.AppUser;
import com.kodaticketing.koda_ticket.repositories.AppUserRepository;
import com.kodaticketing.koda_ticket.repositories.RoleRepository;
import com.kodaticketing.koda_ticket.security.StorePrincipal;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AccountService implements UserDetailsService {
    private final AppUserRepository users;
    private final RoleRepository roles;


    private String normalization(String email){
        return email.strip().toLowerCase(Locale.ROOT);
    }

    @Transactional
    public UserResponse createCustomer(String email, String hash){
        var customer = roles.findById("CUSTOMER").orElseThrow(() -> new IllegalArgumentException("Role tidak ditemukan"));
        var account = new AppUser(normalization(email), hash, customer);
        var saved = users.saveAndFlush(account);
        return UserResponse.from(saved);
    } 


    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String email) {
        var account = users.findByEmail(normalization(email)).orElseThrow(() -> new UsernameNotFoundException("Credential tidak valid"));
        return new StorePrincipal(account);
    }

    @Transactional(readOnly = true)
    public Optional<UserResponse> findActive(long id){
        return users.findByIdAndEnableTrue(id).map(UserResponse::from);
    }

    
}
