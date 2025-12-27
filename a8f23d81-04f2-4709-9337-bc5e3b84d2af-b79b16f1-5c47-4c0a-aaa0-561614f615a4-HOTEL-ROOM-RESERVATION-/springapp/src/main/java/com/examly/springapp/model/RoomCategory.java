package com.examly.springapp.model;

import jakarta.persistence.*;

// Represents the category of rooms (e.g., Deluxe, Standard)
@Entity
@Table(name = "room_category")
public class RoomCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long categoryId; // PK: Unique identifier for room categories

    @Column(nullable = false)
    private String categoryName; // Name of the room category

    // Default Constructor (required by JPA)
    public RoomCategory() {
    }

    // Getters and Setters
    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }
}