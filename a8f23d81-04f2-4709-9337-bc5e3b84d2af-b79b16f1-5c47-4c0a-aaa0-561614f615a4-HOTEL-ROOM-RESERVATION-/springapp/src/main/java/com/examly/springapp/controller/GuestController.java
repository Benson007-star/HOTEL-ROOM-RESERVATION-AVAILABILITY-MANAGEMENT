package com.examly.springapp.controller;

import java.util.List;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.Guest;
import com.examly.springapp.service.GuestService;

@RestController
@RequestMapping("/api/guests")
public class GuestController {
    
    private final GuestService service;

    public GuestController(GuestService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Guest> addGuest(@RequestBody Guest guest) {
        return new ResponseEntity<>(service.addGuest(guest), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Guest>> getAll() {
        return ResponseEntity.ok(service.getAllGuests());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Guest> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getGuestById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Guest> update(@PathVariable Long id, @RequestBody Guest guest) {
        return ResponseEntity.ok(service.updateGuest(id, guest));
    }

    @GetMapping("/phone/{phone}")
    public ResponseEntity<?> byPhone(@PathVariable String phone) {
        List<Guest> list = service.getGuestsByPhone(phone);
        if (list.isEmpty()) return ResponseEntity.status(204).body("No guest found with phone: " + phone);
        return ResponseEntity.ok(list);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<List<Guest>> byEmail(@PathVariable String email) {
        return ResponseEntity.ok(service.getGuestsByEmail(email));
    }
}
