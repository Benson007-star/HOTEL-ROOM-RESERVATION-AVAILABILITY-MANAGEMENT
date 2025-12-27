package com.examly.springapp.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

// Represents an individual room in the hotel
@Entity
@Table(name = "room")
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long roomId; // PK: Unique identifier for each room

    @Column(unique = true, nullable = false)
    private String roomNumber; // The number assigned to the room

    @Column(nullable = false)
    private double pricePerNight; // Price per night for the room

    @Column(nullable = false)
    private boolean available; // Availability status of the room (true or false)

    // Many-to-One relationship with RoomCategory
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "category_id", nullable = false) // categoryId is the FK
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private RoomCategory roomCategory;

    // Default Constructor
    public Room() {
    }

    // Getters and Setters (Only partial for brevity, you should include all)
    public Long getRoomId() {
        return roomId;
    }

    public void setRoomId(Long roomId) {
        this.roomId = roomId;
    }
    // ... other getters/setters for roomNumber, pricePerNight, available
    public RoomCategory getRoomCategory() {
        return roomCategory;
    }

    public void setRoomCategory(RoomCategory roomCategory) {
        this.roomCategory = roomCategory;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}