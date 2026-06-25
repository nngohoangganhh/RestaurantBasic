package com.example.restaurant.mapper;

import com.example.restaurant.dto.category.CategoryRequest;
import com.example.restaurant.dto.category.CategoryResponse;
import com.example.restaurant.entity.Category;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    public CategoryResponse toResponse(Category category){
        CategoryResponse categoryResponse =  new CategoryResponse();
        categoryResponse.setId(category.getId());
        categoryResponse.setName(category.getName());
        categoryResponse.setDisplayOrder(category.getDisplayOrder());
        categoryResponse.setCreateAt(category.getCreateAt());
        categoryResponse.setUpdateAt(category.getCreateAt());
        return categoryResponse;
    }

    public Category toEntity(CategoryRequest categoryRequest){
        Category category = new Category();
        category.setDisplayOrder(categoryRequest.getDisplayOrder());
        category.setName(categoryRequest.getName());
        return category;
    }
    public void toUpdate(Category category,CategoryRequest request){
        category.setName(request.getName());
        category.setDisplayOrder(request.getDisplayOrder());
    }

}
