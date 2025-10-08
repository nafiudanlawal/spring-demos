package com.nafiu.restdemo.events;

import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class VenueRepository {
    private final List<Venue> venues = List.of(
            new Venue(100, "Grand Ceaser", "Atlas Avenue 25", "Atlanta", "USA"),
            new Venue(101, "Los Hemanos", "JK Rowling Street 48", "New York", "USA")
    );

    public List<Venue> findAll(){
        return venues;
    }
    public Optional<Venue> findById(int id){
        return venues.stream().filter(venue -> venue.id() == id).findAny();
    }
}
