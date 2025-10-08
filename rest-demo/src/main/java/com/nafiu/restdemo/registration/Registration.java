package com.nafiu.restdemo.registration;

public record Registration(
        Integer id,
        Integer productId,
        String ticketCode,
        String attendeeName
) {
}
