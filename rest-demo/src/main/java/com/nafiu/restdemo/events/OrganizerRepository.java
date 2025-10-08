package com.nafiu.restdemo.events;

import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class OrganizerRepository {
    private final List<Organizer> organizers = List.of(
            new Organizer(100, "Gampro GH", "Ghana's finest organizers"),
            new Organizer(101, "Mandela NL", "Netherland's finest organizers and promoter")
    );

    public List<Organizer> findAll(){
        return organizers;
    }
}
