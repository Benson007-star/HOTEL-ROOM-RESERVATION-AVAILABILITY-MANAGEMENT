package com.examly.springapp.service;

import java.util.List;
import org.springframework.data.domain.Page;
import com.examly.springapp.model.RoomCategory;

public interface RoomCategoryService {

    RoomCategory addCategory(RoomCategory category);

    List<RoomCategory> getAllCategories();

    RoomCategory getCategoryById(Long id);

    RoomCategory updateCategory(Long id, RoomCategory category);

    Page<RoomCategory> getPage(int page, int size);
}
