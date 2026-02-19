package com.centurion.campusbooking.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "venue_id", nullable = false)
    private Venue venue;

    @Column(nullable = false)
    private LocalDate bookingDate;

    private LocalTime startTime;

    private LocalTime endTime;

    private Boolean fullDay = false;

    @Enumerated(EnumType.STRING)
    private BookingStatus status;

    private String title;

    private String description;
    
    private Integer attendees;
    
    private String equipmentRequired; // Stored as CSV

    public enum BookingStatus {
        PENDING,
        APPROVED,
        REJECTED
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Integer getAttendees() { return attendees; }
    public void setAttendees(Integer attendees) { this.attendees = attendees; }
    public List<String> getEquipmentRequired() {
        if (this.equipmentRequired == null || this.equipmentRequired.isEmpty()) {
            return new ArrayList<>();
        }
        return new ArrayList<>(Arrays.asList(this.equipmentRequired.split(",")));
    }

    public void setEquipmentRequired(List<String> equipmentRequired) {
        if (equipmentRequired == null || equipmentRequired.isEmpty()) {
            this.equipmentRequired = null;
        } else {
            this.equipmentRequired = String.join(",", equipmentRequired);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public Venue getVenue() { return venue; }
    public void setVenue(Venue venue) { this.venue = venue; }
    public LocalDate getBookingDate() { return bookingDate; }
    public void setBookingDate(LocalDate bookingDate) { this.bookingDate = bookingDate; }
    public LocalTime getStartTime() { return startTime; }
    public void setStartTime(LocalTime startTime) { this.startTime = startTime; }
    public LocalTime getEndTime() { return endTime; }
    public void setEndTime(LocalTime endTime) { this.endTime = endTime; }
    public Boolean getFullDay() { return fullDay; }
    public void setFullDay(Boolean fullDay) { this.fullDay = fullDay; }
    public BookingStatus getStatus() { return status; }
    public void setStatus(BookingStatus status) { this.status = status; }
}
