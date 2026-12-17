package com.kodaticketing.koda_ticket.services.Auth;

import java.time.Duration;
import java.time.Instant;
import java.util.List;

import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import com.kodaticketing.koda_ticket.config.auth.JwtProperties;
import com.kodaticketing.koda_ticket.dto.Auth.TokenResponse;
import com.kodaticketing.koda_ticket.security.StorePrincipal;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TokenService {
    private final JwtEncoder jwtEncoder;
    private final JwtProperties properties;

    public TokenResponse issue(StorePrincipal principal){
        var now = Instant.now();
        var lifetime = Duration.ofMinutes(properties.ttlMinutes());
        var header = JwsHeader.with(MacAlgorithm.HS256).type("JWT").build();
        var claims = JwtClaimsSet.builder()
                    .issuer(properties.issuer())
                    .subject(principal.getUserId().toString())
                    .audience(List.of(properties.audience()))
                    .issuedAt(now)
                    .expiresAt(now.plus(lifetime))
                    .claim("roles", principal.getRoleCodes()).build();

        var parameters = JwtEncoderParameters.from(header, claims);
        var token = jwtEncoder.encode(parameters).getTokenValue();
        return new TokenResponse(token, "Bearer", lifetime.toSeconds());
    }
}
