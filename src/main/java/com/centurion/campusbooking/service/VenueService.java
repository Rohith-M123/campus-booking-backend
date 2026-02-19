package com.centurion.campusbooking.service;

import com.centurion.campusbooking.entity.Venue;
import com.centurion.campusbooking.repository.VenueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VenueService {

    @Autowired
    private VenueRepository venueRepository;

    public List<Venue> getAllVenues() {
        return venueRepository.findAll();
    }

    public Venue getVenueById(Long id) {
        return venueRepository.findById(id).orElseThrow(() -> new RuntimeException("Venue not found"));
    }

    public Venue createVenue(Venue venue) {
        return venueRepository.save(venue);
    }

    public Venue updateVenue(Long id, Venue venueDetails) {
        Venue venue = getVenueById(id);
        venue.setName(venueDetails.getName());
        venue.setCategory(venueDetails.getCategory());
        venue.setCapacity(venueDetails.getCapacity());
        venue.setApprovalRequired(venueDetails.getApprovalRequired());
        venue.setLocation(venueDetails.getLocation());
        venue.setType(venueDetails.getType());
        venue.setImage(venueDetails.getImage());
        venue.setEquipment(venueDetails.getEquipment());
        return venueRepository.save(venue);
    }

    public void deleteVenue(Long id) {
        venueRepository.deleteById(id);
    }
}
