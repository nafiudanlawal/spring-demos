package com.nafiu.restdemo.registration;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;

@Document("registrations")
public record Registration(
        @Id String id,
        @NotNull(message = "Product id is required")
        Integer productId,
        String ticketCode,
        @NotBlank(message = "AttendeeName is required")
        String attendeeName,

        BigDecimal amount,
        String eventName
) {
}
