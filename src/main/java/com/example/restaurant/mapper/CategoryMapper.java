package com.example.restaurant.mapper;

import com.example.restaurant.dto.category.CategoryResponse;
import com.example.restaurant.entity.Category;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class CategoryMapper {

    public CategoryResponse toResponse(Category category){
        CategoryResponse categoryResponse =  new CategoryResponse();
        categoryResponse.setId(category.getId());
        categoryResponse.setName(category.getName());
        categoryResponse.setDisplayOrder(category.getDisplayOrder());
        categoryResponse.setUpdateAt(LocalDateTime.now());
        categoryResponse.setUpdateAt(LocalDateTime.now());
        return categoryResponse;
    }

}
