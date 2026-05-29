package com.ecommerce.ProductManagement.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
public class CategoryResponseDTO {
    private List<CategoryDTO> categories;
    private Integer totalCategories;
}

