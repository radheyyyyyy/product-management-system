package com.ecommerce.ProductManagement.service;

import com.ecommerce.ProductManagement.DTO.AddCategoryDTO;
import com.ecommerce.ProductManagement.DTO.CategoryDTO;
import com.ecommerce.ProductManagement.DTO.CategoryResponseDTO;
import com.ecommerce.ProductManagement.DTO.SuccessResponseDTO;
import com.ecommerce.ProductManagement.Mapper.CategoryMapper;
import com.ecommerce.ProductManagement.Mapper.CategoryMapperResponseDTO;
import com.ecommerce.ProductManagement.Repository.CategoryRepository;
import com.ecommerce.ProductManagement.exception.CategoryNotFound;
import com.ecommerce.ProductManagement.models.Categories;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
    private final CategoryMapper mapper;
    private final CategoryMapperResponseDTO categoryMapperResponseDTO;
    private final CategoryRepository categoryRepository;
    public CategoryService(CategoryMapper mapper, CategoryRepository categoryRepository,CategoryMapperResponseDTO categoryMapperResponseDTO){
        this.mapper=mapper;
        this.categoryRepository=categoryRepository;
        this.categoryMapperResponseDTO=categoryMapperResponseDTO;
    }

    public CategoryResponseDTO getCategories(){
        List<CategoryDTO> categoryDTOList=categoryMapperResponseDTO.toDTO(categoryRepository.findAll());
        return new CategoryResponseDTO(categoryDTOList,categoryDTOList.size());
    }

    public SuccessResponseDTO addCategory(AddCategoryDTO input){
        Categories category=mapper.toEntity(input);
        if(categoryRepository.findByName(input.getName()).isPresent()){
            return new SuccessResponseDTO("Category is already added",200);
        }
        if(input.getParentCategory()!=null) {
            Categories parentCategory=categoryRepository.findById(input.getParentCategory()).orElseThrow(()->new RuntimeException("Parent Category not found"));
            category.setParentCategory(parentCategory);
        }
        categoryRepository.save(category);
        return new SuccessResponseDTO("Category Added Successfully",200);

    }
    public SuccessResponseDTO updateCategory(AddCategoryDTO input,Long id){
        Categories category=categoryRepository.findById(id).orElseThrow(()-> new CategoryNotFound("no category found"));
        category.setName(input.getName());
        category.setDescription(input.getDescription());
        categoryRepository.save(category);
        return new SuccessResponseDTO("Category updated successfully",200);
    }

    public SuccessResponseDTO deleteCategory(Long id){
        Categories category=categoryRepository.findById(id).orElseThrow(()-> new CategoryNotFound("no category found"));
        category.setIsDeleted(true);
        return new SuccessResponseDTO("Category deleted successfully",200);
    }

}
