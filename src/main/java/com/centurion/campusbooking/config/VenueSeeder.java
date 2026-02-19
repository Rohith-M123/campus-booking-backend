package com.centurion.campusbooking.config;

import com.centurion.campusbooking.entity.Venue;
import com.centurion.campusbooking.repository.VenueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class VenueSeeder implements CommandLineRunner {

    @Autowired
    private VenueRepository venueRepository;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Checking Venues...");
        
        // Venues from constants.ts
        seedVenue("Main Auditorium", "HALL", 1000, "Block A", "Auditorium", 
                 Arrays.asList("Projector", "PA System", "Stage Lighting"), 
                 "https://images.unsplash.com/photo-1501281668745-f7f57925c3b4?auto=format&fit=crop&q=80&w=800");

        seedVenue("Smart Classroom 201", "ACADEMIC", 60, "Academic Block", "Smart Classroom", 
                 Arrays.asList("Projector", "Smart Board"), 
                 "https://images.unsplash.com/photo-1523050854058-8df90110c9f1?auto=format&fit=crop&q=80&w=800");

        seedVenue("Computer Lab 1", "ACADEMIC", 40, "Science Wing", "Laboratory", 
                 Arrays.asList("PCs", "LAN", "AC"), 
                 "https://images.unsplash.com/photo-1517245386807-bb43f82c33c4?auto=format&fit=crop&q=80&w=800");

        seedVenue("Football Ground", "SPORTS", 5000, "East Campus", "Ground", 
                 Arrays.asList("Goal Posts", "Floodlights"), 
                 "https://images.unsplash.com/photo-1529900748604-07564a03e7a6?auto=format&fit=crop&q=80&w=800");

        seedVenue("Basketball Court", "SPORTS", 100, "Sports Complex", "Court", 
                 Arrays.asList("Hoops", "Scoreboard"), 
                 "https://images.unsplash.com/photo-1546519638-68e109498ffc?auto=format&fit=crop&q=80&w=800");

        seedVenue("Seminar Hall B", "ACADEMIC", 150, "Block B", "Seminar Hall", 
                 Arrays.asList("Mic", "Speakers", "Podium"), 
                 "https://images.unsplash.com/photo-1431540015161-0bf868a2d407?auto=format&fit=crop&q=80&w=800");

        seedVenue("Gallery Hall", "HALL", 250, "Arts Wing", "Gallery Hall", 
                 Arrays.asList("Spotlights", "Gallery Hanging System"), 
                 "https://images.unsplash.com/photo-1554907984-15263bfd63bd?auto=format&fit=crop&q=80&w=800");

        System.out.println("Venue Check Complete.");
    }

    private void seedVenue(String name, String category, int capacity, String location, String type, List<String> equipment, String image) {
        if (!venueRepository.existsByName(name)) {
            Venue v = new Venue();
            v.setName(name);
            v.setCategory(category);
            v.setCapacity(capacity);
            v.setLocation(location);
            v.setType(type);
            v.setEquipment(equipment);
            v.setImage(image);
            venueRepository.save(v);
            System.out.println("Seeded Venue: " + name);
        }
    }
}
