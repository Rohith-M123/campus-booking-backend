package com.centurion.campusbooking.repository;

import com.centurion.campusbooking.entity.Venue;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VenueRepository extends JpaRepository<Venue, Long> {
    boolean existsByName(String name);
}
