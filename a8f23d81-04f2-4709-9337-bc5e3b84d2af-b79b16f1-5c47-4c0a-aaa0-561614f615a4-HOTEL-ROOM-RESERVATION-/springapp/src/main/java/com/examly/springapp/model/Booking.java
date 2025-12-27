package com.examly.springapp.model;

import jakarta.persistence.*;
import java.time.LocalDate;

// Represents a customer booking with check-in and check-out dates
@Entity
@Table(name = "booking")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookingId; // PK: Unique identifier for the booking

    @Column(nullable = false)
    private LocalDate checkInDate; // Date of check-in for the booking

    @Column(nullable = false)
    private LocalDate checkOutDate; // Date of check-out for the booking

    // Many-to-One relationship with Room (roomId is the FK)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;

    // Many-to-One relationship with Guest (guestId is the FK)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "guest_id", nullable = false)
    private Guest guest;

    // Default Constructor
    public Booking() {
    }

    // Getters and Setters (Only partial for brevity, you should include all)
    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(LocalDate checkInDate) {
        this.checkInDate = checkInDate;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(LocalDate checkOutDate) {
        this.checkOutDate = checkOutDate;
    }
    
    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public Guest getGuest() {
        return guest;
    }

    public void setGuest(Guest guest) {
        this.guest = guest;
    }
}