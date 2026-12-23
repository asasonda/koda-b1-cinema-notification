package com.kodaticketing.koda_ticket.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Validated
@ConfigurationProperties("koda-ticket.notification")
public record NotificationProperties(
    @NotBlank
    String baseUrl,
    
    @Min(1)
    int connectTimeoutMs,

    @Min(1)
    int readTimeoutMs
){}
