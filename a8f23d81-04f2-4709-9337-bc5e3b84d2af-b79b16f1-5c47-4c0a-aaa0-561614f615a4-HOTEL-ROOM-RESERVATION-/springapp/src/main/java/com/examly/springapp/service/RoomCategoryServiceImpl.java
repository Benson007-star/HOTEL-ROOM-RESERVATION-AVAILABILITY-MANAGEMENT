package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.repository.RoomCategoryRepo;

@Service
public class RoomCategoryServiceImpl implements RoomCategoryService {

    private final RoomCategoryRepo repo;

    public RoomCategoryServiceImpl(RoomCategoryRepo repo) {
        this.repo = repo;
    }

    @Override
    public RoomCategory addCategory(RoomCategory category) {
        return repo.save(category);
    }

    @Override
    public List<RoomCategory> getAllCategories() {
        return repo.findAll();
    }

    @Override
    public RoomCategory getCategoryById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public RoomCategory updateCategory(Long id, RoomCategory category) {
        RoomCategory existing = getCategoryById(id);
        if (existing != null) {
            existing.setCategoryName(category.getCategoryName());
            return repo.save(existing);
        }
        return null;
    }

    @Override
    public Page<RoomCategory> getPage(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return repo.findAll(pageable);
    }
}
