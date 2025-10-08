package com.nafiu.restdemo.events;

import java.math.BigDecimal;

public record Product(
        int id,
        int EventId,
        String name,
        BigDecimal price
) {
}
