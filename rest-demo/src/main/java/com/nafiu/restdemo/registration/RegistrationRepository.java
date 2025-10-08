package com.nafiu.restdemo.registration;

import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class RegistrationRepository {
    private static final AtomicInteger ID_GENERATOR = new AtomicInteger();

    private final Map<String, Registration> registrationsByTicketCode = new ConcurrentHashMap<>();

    public Registration create(Registration registration) {
        int id = ID_GENERATOR.incrementAndGet();
        String ticketCode = UUID.randomUUID().toString();
        var saved = new Registration(id, registration.productId(), ticketCode, registration.attendeeName());
        registrationsByTicketCode.put(ticketCode, saved);
        return saved;
    }

    private final List<Registration> registrations = List.of(
            new Registration(100, 100, "101xABC", "Michael Sambou"),
            new Registration(100, 101, "101xZYX", "Nadia Lawal"),
            new Registration(100, 101, "100xABC", "Nadia Nafiu")
    );

    public Optional<Registration> findByTicketCode(String ticketCode) {
        return Optional.ofNullable(registrationsByTicketCode.get(ticketCode));
    }

    public Registration update(Registration registration) {
        String ticketCode = registration.ticketCode();
        var opt = findByTicketCode(ticketCode);
        if (opt.isPresent()) {
            var existing = opt.get();
            Registration updatedRegistration = new Registration(
                    existing.id(),
                    existing.productId(),
                    existing.ticketCode(),
                    registration.attendeeName()
            );

            registrationsByTicketCode.put(ticketCode, updatedRegistration);
            return updatedRegistration;
        } else {
            throw new NoSuchElementException(
                    "Registration with ticketCode: " + registration.ticketCode() + "does not exist."
            );
        }
    }

    public void deleteByTicketCode(String ticketCode) {
        registrationsByTicketCode.remove(ticketCode);
    }
}
