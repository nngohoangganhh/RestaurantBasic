package com.example.restaurant.service.impl;

import com.example.restaurant.dto.category.CategoryRequest;
import com.example.restaurant.dto.category.CategoryResponse;
import com.example.restaurant.entity.Category;
import com.example.restaurant.exception.ResourceAlreadyExistsException;
import com.example.restaurant.exception.ResourceNotFoundException;
import com.example.restaurant.mapper.CategoryMapper;
import com.example.restaurant.repository.CategoryRepository;
import com.example.restaurant.service.CategoryService;

import lombok.AllArgsConstructor;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    // Tất cả danh muc
    @Override
    public List<CategoryResponse> getCategory() {
        return categoryRepository.findAll().stream()
                // .map(category -> categoryMapper.toResponse(category))
                .map(categoryMapper::toResponse)
                .toList();
    }

    // Tạo mới danh mục
    @Override
    public CategoryResponse createCategory(CategoryRequest request) {
        String name = request.getName().trim();
        if (categoryRepository.existsByName(name)) throw new ResourceAlreadyExistsException(name);
        Category category = new Category();
        category.setName(name);
        category.setDisplayOrder(request.getDisplayOrder());
        category.setCreateAt(LocalDateTime.now());
        category.setUpdateAt(LocalDateTime.now());
        Category createCategory = categoryRepository.save(category);
        return categoryMapper.toResponse(createCategory);
    }

    // Sửa danh mục
    @Override
    public CategoryResponse updateCategory(CategoryRequest request, UUID id) {
        Category category =
                categoryRepository
                        .findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException("Category", id));
        String name = request.getName().trim();
        if (categoryRepository.existsByNameAndIdNot(name, id)) {
            throw new ResourceAlreadyExistsException("Tên category đã tồn tại");
        }
        category.setName(name);
        category.setDisplayOrder(request.getDisplayOrder());
        category.setUpdateAt(LocalDateTime.now());

        Category updateCategory = categoryRepository.save(category);
        return categoryMapper.toResponse(updateCategory);
    }

    // Xóa danh mục
    @Override
    public void deleteCategory(UUID id) {
        Category category =
                categoryRepository
                        .findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException("Category", id));
        categoryRepository.delete(category);
    }
}
