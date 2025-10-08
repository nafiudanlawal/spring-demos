package com.nafiu.restdemo.events;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record Product(
        int id,
        int EventId,
        String name,
        @NotNull(message = "Price is required")
        @Min(value = 0, message = "Price must be zero or more")
        BigDecimal price
) {
}
