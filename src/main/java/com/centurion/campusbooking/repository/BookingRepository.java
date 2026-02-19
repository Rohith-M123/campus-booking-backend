package com.centurion.campusbooking.repository;

import com.centurion.campusbooking.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUserId(Long userId);
    List<Booking> findByVenueId(Long venueId);

    @Query("SELECT b FROM Booking b WHERE b.venue.id = :venueId AND b.bookingDate = :date AND b.status != 'REJECTED' " +
           "AND ((b.fullDay = true) OR (:fullDay = true) OR " +
           "(b.startTime < :endTime AND b.endTime > :startTime))")
    List<Booking> findConflictingBookings(@Param("venueId") Long venueId, 
                                          @Param("date") LocalDate date, 
                                          @Param("startTime") LocalTime startTime, 
                                          @Param("endTime") LocalTime endTime,
                                          @Param("fullDay") Boolean fullDay);
}
