
package com.examly.springapp.controller;

import java.util.List;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.Room;
import com.examly.springapp.service.RoomService;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    private final RoomService service;
    public RoomController(RoomService service){ this.service = service; }

    @PostMapping
    public ResponseEntity<Room> addRoom(@RequestBody Room room){
        return new ResponseEntity<>(service.addRoom(room), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Room>> getAll(){
        return ResponseEntity.ok(service.getAllRooms());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Room> getById(@PathVariable Long id){
        return ResponseEntity.ok(service.getRoomById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Room> update(@PathVariable Long id,@RequestBody Room r){
        return ResponseEntity.ok(service.updateRoom(id,r));
    }

    @GetMapping("/category/{name}")
    public ResponseEntity<List<Room>> byCategory(@PathVariable String name){
        return ResponseEntity.ok(service.getRoomsByCategoryName(name));
    }

    @GetMapping("/number/{number}")
    public ResponseEntity<?> byNumber(@PathVariable String number){
        List<Room> list = service.getRoomByNumber(number);
        if(list.isEmpty()) return ResponseEntity.status(404).body("No room found with number: "+number);
        return ResponseEntity.ok(list);
    }
}

