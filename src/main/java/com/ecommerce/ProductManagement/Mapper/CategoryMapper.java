package com.ecommerce.ProductManagement.Mapper;

import com.ecommerce.ProductManagement.DTO.AddCategoryDTO;
import com.ecommerce.ProductManagement.models.Categories;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    @Mapping(target = "id",ignore = true)
    @Mapping(target = "created_At",ignore = true)
    @Mapping(target = "updated_at",ignore = true)
    @Mapping(target = "parentCategory",ignore = true)
    Categories toEntity(AddCategoryDTO input);

}
