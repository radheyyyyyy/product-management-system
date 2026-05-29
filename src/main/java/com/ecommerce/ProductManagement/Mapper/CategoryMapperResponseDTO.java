package com.ecommerce.ProductManagement.Mapper;

import com.ecommerce.ProductManagement.DTO.CategoryDTO;
import com.ecommerce.ProductManagement.models.Categories;
import com.ecommerce.ProductManagement.models.Products;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class CategoryMapperResponseDTO {
    public List<CategoryDTO> toDTO(List<Categories> categories){
        return categories.stream().map(category->new CategoryDTO(
                category.getId(),
                category.getName(),
                category.getDescription(),
                category.getProductsList().stream().map(Products::getName).collect(Collectors.toList())
        )).toList();
    }
}
