package com.examly.springapp.model;

import jakarta.persistence.*;

// Represents a guest who stays in the hotel
@Entity
@Table(name = "guest")
public class Guest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long guestId; // PK: Unique identifier for the guest

    @Column(nullable = false)
    private String name; // Name of the guest

    @Column(nullable = false)
    private String phone; // Phone number of the guest

    @Column(unique = true, nullable = false)
    private String email; // Email address of the guest

    // Default Constructor
    public Guest() {
    }

    // Getters and Setters (Only partial for brevity, you should include all)
    public Long getGuestId() {
        return guestId;
    }

    public void setGuestId(Long guestId) {
        this.guestId = guestId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}