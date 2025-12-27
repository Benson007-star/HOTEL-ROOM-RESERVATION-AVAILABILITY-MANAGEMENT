package com.examly.springapp.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Guest;
import com.examly.springapp.repository.GuestRepo;

@Service
public class GuestServiceImpl implements GuestService {
    
    private final GuestRepo repo;

    public GuestServiceImpl(GuestRepo repo) {
        this.repo = repo;
    }

    @Override
    public Guest addGuest(Guest guest) {
        return repo.save(guest);
    }

    @Override
    public List<Guest> getAllGuests() {
        return repo.findAll();
    }

    @Override
    public Guest getGuestById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public Guest updateGuest(Long id, Guest guest) {
        Guest existing = getGuestById(id);
        if (existing != null) {
            existing.setName(guest.getName());
            existing.setPhone(guest.getPhone());
            existing.setEmail(guest.getEmail());
            return repo.save(existing);
        }
        return null;
    }

    @Override
    public List<Guest> getGuestsByPhone(String phone) {
        return repo.findByPhone(phone);
    }

    @Override
    public List<Guest> getGuestsByEmail(String email) {
        return repo.findByEmail(email);
    }
}
