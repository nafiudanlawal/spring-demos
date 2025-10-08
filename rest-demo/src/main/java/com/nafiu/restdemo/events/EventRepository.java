package com.nafiu.restdemo.events;

import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public class EventRepository {
    private final List<Event> events = List.of(
            new Event(
                    100,
                    "Music Award 2025",
                    new Organizer(100, "Gampro GH", "Ghana's finest organizers"),
                    new Venue(100, "Grand Ceaser", "Atlas Avenue 25", "Atlanta", "USA"),
                    LocalDate.of(2025,10,23),
                    LocalDate.of(2025,10,23)

            ),
            new Event(
                    100,
                    "Movie Premiere",
                    new Organizer(100, "Gampro GH", "Ghana's finest organizers"),
                    new Venue(101, "Los Hemanos", "JK Rowling Street 48", "New York", "USA"),
                    LocalDate.of(2025,11,23),
                    LocalDate.of(2025,11,23)

            ),
            new Event(
                    100,
                    "Balon Dor Award 2025",
                    new Organizer(101, "Mandela NL", "Netherland's finest organizers and promoter"),
                    new Venue(100, "Grand Ceaser", "Atlas Avenue 25", "Atlanta", "USA"),
                    LocalDate.of(2025,10,16),
                    LocalDate.of(2025,10,18)

            )
    );

    public List<Event> findAll() {
        return events;
    }

    public List<Event> findByOrganizerId(int organizerId){
        return events.stream().filter(event -> event.organizer().id() == organizerId).toList();
    }

    public Optional<Event> findById(int id){
        return events.stream().filter(event -> event.id() == id).findAny();
    }
}
