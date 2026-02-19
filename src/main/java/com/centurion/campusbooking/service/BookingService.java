package com.centurion.campusbooking.service;

import com.centurion.campusbooking.entity.Booking;
import com.centurion.campusbooking.entity.User;
import com.centurion.campusbooking.entity.Venue;
import com.centurion.campusbooking.repository.BookingRepository;
import com.centurion.campusbooking.repository.UserRepository;
import com.centurion.campusbooking.repository.VenueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private VenueRepository venueRepository;

    @Autowired
    private UserRepository userRepository;

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public List<Booking> getUserBookings(String email) {
        User user = userRepository.findByEmail(email).orElseThrow();
        return bookingRepository.findByUserId(user.getId());
    }

    public Booking createBooking(Booking bookingRequest, String userEmail) {
        Venue venue = venueRepository.findById(bookingRequest.getVenue().getId())
                .orElseThrow(() -> new RuntimeException("Venue not found"));

        // Check for conflicts
        List<Booking> conflicts = bookingRepository.findConflictingBookings(
                venue.getId(),
                bookingRequest.getBookingDate(),
                bookingRequest.getStartTime(),
                bookingRequest.getEndTime(),
                bookingRequest.getFullDay()
        );

        if (!conflicts.isEmpty()) {
            throw new RuntimeException("Venue is already booked for the selected time.");
        }

        User user = userRepository.findByEmail(userEmail).orElseThrow();
        bookingRequest.setUser(user);
        bookingRequest.setVenue(venue);
        bookingRequest.setStatus(venue.getApprovalRequired() ? Booking.BookingStatus.PENDING : Booking.BookingStatus.APPROVED);

        return bookingRepository.save(bookingRequest);
    }

    public Booking approveBooking(Long id) {
        Booking booking = bookingRepository.findById(id).orElseThrow();
        booking.setStatus(Booking.BookingStatus.APPROVED);
        return bookingRepository.save(booking);
    }

    public Booking rejectBooking(Long id) {
        Booking booking = bookingRepository.findById(id).orElseThrow();
        booking.setStatus(Booking.BookingStatus.REJECTED);
        return bookingRepository.save(booking);
    }
}
