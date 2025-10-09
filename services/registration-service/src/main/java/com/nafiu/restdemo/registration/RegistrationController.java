package com.nafiu.restdemo.registration;

import com.nafiu.restdemo.events.Event;
import com.nafiu.restdemo.events.EventsClient;
import com.nafiu.restdemo.events.Product;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@RestController
@RequestMapping(path = "/registrations")
public class RegistrationController {
    private final RegistrationRepository registrationRepository;
    private final EventsClient eventsClient;

    public RegistrationController(RegistrationRepository registrationRepository, EventsClient eventsClient) {
        this.registrationRepository = registrationRepository;
        this.eventsClient = eventsClient;
    }

    @PostMapping()
    public Registration create(@RequestBody @Valid Registration registration) {
        Product product = eventsClient.getProductById(registration.productId());

        Event event = eventsClient.getEventById(product.eventId());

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

    @GetMapping
    public List<Registration> getRegistrations(){
        return registrationRepository.findAll();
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
