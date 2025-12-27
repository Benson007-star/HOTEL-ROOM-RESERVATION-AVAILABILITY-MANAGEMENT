package com.examly.springapp.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.service.RoomCategoryService;

@RestController
@RequestMapping("/api/room-categories")
public class RoomCategoryController {

    private final RoomCategoryService service;

    public RoomCategoryController(RoomCategoryService service) {
        this.service = service;
    }

    // POST
    @PostMapping
    public ResponseEntity<?> createCategory(
            @RequestBody(required = false) RoomCategory category) {

        if (category == null) {
            return ResponseEntity.badRequest().build();
        }

        return new ResponseEntity<>(service.addCategory(category), HttpStatus.CREATED);
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<?> getAllCategories() {

        List<RoomCategory> list = service.getAllCategories();

        if (list.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(list);
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getCategoryById(@PathVariable Long id) {

        RoomCategory category = service.getCategoryById(id);

        if (category == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Room category not found");
        }

        return ResponseEntity.ok(category);
    }

    // PUT
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCategory(
            @PathVariable Long id,
            @RequestBody RoomCategory category) {

        return ResponseEntity.ok(service.updateCategory(id, category));
    }

    // DELETE (not tested yet)
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable Long id) {
        return ResponseEntity.ok().build();
    }

    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<RoomCategory>> getPage(@PathVariable int page, @PathVariable int size) {
        return ResponseEntity.ok(service.getPage(page, size));
    }
}

