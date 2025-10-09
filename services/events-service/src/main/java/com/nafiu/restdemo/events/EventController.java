package com.nafiu.restdemo.events;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@RestController
public class EventController {
    private final OrganizerRepository organizerRepository;
    private final EventRepository eventRepository;
    private final ProductRepository productRepository;

    private final VenueRepository venueRepository;

    public EventController(
            OrganizerRepository organizerRepository,
            EventRepository eventRepository,
            ProductRepository productRepository,
            VenueRepository venueRepository
    ) {
        this.organizerRepository = organizerRepository;
        this.eventRepository = eventRepository;
        this.productRepository = productRepository;
        this.venueRepository = venueRepository;
    }

    @GetMapping("/organizers")
    public List<Organizer> getOrganizers() {
        return organizerRepository.findAll();
    }

    @RequestMapping(method = RequestMethod.GET, path = "/events")
    public List<Event> getEventByOrganizer(@RequestParam Optional<Integer> organizerId) {
        if(organizerId.isEmpty()){
            return eventRepository.findAll();
        }
        return eventRepository.findByOrganizerId(organizerId.get());
    }

    @GetMapping(path = "/events/{id}")
    public Event getEventById(@PathVariable("id") int eventId) {
        return eventRepository.findById(eventId).orElseThrow(
                () -> new NoSuchElementException("Event with id:" + eventId + " not found")
        );
    }

    @GetMapping(path = "/products")
    public List<Product> getProductsByEvent(@RequestParam("eventId") Optional<Integer> eventId) {
        if(eventId.isEmpty()){
            return productRepository.findAll();
        }
        return productRepository.findByEventId(eventId.get());
    }
    @GetMapping(path = "/products/{id}")
    public Product getProductById(@PathVariable("id")  int id) {
        return productRepository.findById(id).orElseThrow(
                () -> new NoSuchElementException("Product with id:" + id + " not found")
        );
    }

    @GetMapping(path = "/venues")
    public List<Venue> getVenues() {
        return venueRepository.findAll();
    }
    @GetMapping(path = "/venues/{id}")
    public Venue getVenue(@PathVariable("id") int venueId) {
        return venueRepository.findById(venueId).orElseThrow(
                () -> new NoSuchElementException("Venue with id:" + venueId + " not found")
        );
    }
}
