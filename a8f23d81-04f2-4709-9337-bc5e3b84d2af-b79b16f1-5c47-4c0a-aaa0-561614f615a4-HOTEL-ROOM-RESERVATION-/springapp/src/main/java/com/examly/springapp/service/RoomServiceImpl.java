package com.examly.springapp.service;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Room;
import com.examly.springapp.repository.RoomRepo;

@Service
public class RoomServiceImpl implements RoomService {

    private final RoomRepo repo;

    public RoomServiceImpl(RoomRepo repo) {
        this.repo = repo;
    }

    public Room addRoom(Room room) {
        return repo.save(room);
    }

    public List<Room> getAllRooms() {
        return repo.findAll();
    }

    public Room getRoomById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Room updateRoom(Long id, Room room) {
        Room r = getRoomById(id);
        if (r != null) {
            r.setRoomNumber(room.getRoomNumber());
            r.setPricePerNight(room.getPricePerNight());
            r.setAvailable(room.isAvailable());
            r.setRoomCategory(room.getRoomCategory());
            return repo.save(r);
        }
        return r;
    }

    public List<Room> getRoomsByCategoryName(String name) {
        return repo.findAll().stream()
                .filter(r -> r.getRoomCategory() != null && r.getRoomCategory().getCategoryName() != null && r.getRoomCategory().getCategoryName().equals(name))
                .collect(Collectors.toList());
    }

    public List<Room> getRoomByNumber(String number) {
        return repo.findByRoomNumber(number);
    }
}

