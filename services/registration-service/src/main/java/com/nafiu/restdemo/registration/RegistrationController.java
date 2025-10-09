package com.nafiu.restdemo.registration;

import com.nafiu.restdemo.events.Event;
import com.nafiu.restdemo.events.Product;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.NoSuchElementException;
import java.util.UUID;

@RestController
@RequestMapping(path = "/registrations")
public class RegistrationController {
    private final RegistrationRepository registrationRepository;
    private final WebClient webClient;

    public RegistrationController(RegistrationRepository registrationRepository, WebClient webClient) {
        this.registrationRepository = registrationRepository;
        this.webClient = webClient;
    }

    @PostMapping()
    public Registration create(@RequestBody @Valid Registration registration) {
        Product product = webClient.get()
                .uri("/products/{id}", registration.productId())
                .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .retrieve()
                .bodyToMono(Product.class)
                .block();

        Event event = webClient.get()
                .uri("/events/{id}", product.eventId())
                .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .retrieve()
                .bodyToMono(Event.class)
                .block();

        String ticketCode = UUID.randomUUID().toString();

        return registrationRepository.save(new Registration(
                null,
                registration.productId(),
                ticketCode,
                registration.attendeeName(),
                product.price(),
                event.name()
        ));
    }

    @GetMapping(path = "/{ticketCode}")
    public Registration get(@PathVariable("ticketCode") String ticketCode) {
        return registrationRepository.findByTicketCode(ticketCode).orElseThrow(
                () -> new NoSuchElementException("Registration with ticketCode: " + ticketCode + " not found")
        );
    }

    @PutMapping
    public Registration update(@RequestBody Registration registration) {
        var existing = registrationRepository.findByTicketCode(registration.ticketCode()).orElseThrow(
                () -> new NoSuchElementException("Registration with ticketCode: "
                        + registration.ticketCode() + " not found")
        );
        return registrationRepository.save(new Registration(
                existing.id(),
                existing.productId(),
                existing.ticketCode(),
                registration.attendeeName(),
                registration.amount(),
                registration.eventName()
        ));
    }

    @DeleteMapping(path = "/{ticketCode}")
    public void delete(@PathVariable("ticketCode") String ticketCode) {
        registrationRepository.deleteByTicketCode(ticketCode);
    }
}
