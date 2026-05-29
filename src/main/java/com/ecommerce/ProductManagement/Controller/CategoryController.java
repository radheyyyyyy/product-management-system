package com.ecommerce.ProductManagement.Controller;


import com.ecommerce.ProductManagement.DTO.AddCategoryDTO;
import com.ecommerce.ProductManagement.DTO.CategoryResponseDTO;
import com.ecommerce.ProductManagement.DTO.SuccessResponseDTO;
import com.ecommerce.ProductManagement.service.CategoryService;
import com.ecommerce.ProductManagement.validationSequence.ValidationSequence;
import jakarta.validation.Valid;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
public class CategoryController {
    final private CategoryService categoryService;
    public CategoryController(CategoryService categoryService){
        this.categoryService=categoryService;
    }
    @GetMapping("/category")
    public ResponseEntity<CategoryResponseDTO> getCategories(){
        return ResponseEntity.ok(categoryService.getCategories());
    }
    @PostMapping("/category/add")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SuccessResponseDTO> addCategory(@RequestBody @Validated(ValidationSequence.class) AddCategoryDTO input){
        return ResponseEntity.ok(categoryService.addCategory(input));
    }

    @PutMapping("/category/update/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SuccessResponseDTO> updateCategory(@RequestBody @Validated(ValidationSequence.class) AddCategoryDTO input,@PathVariable Long id){
        return ResponseEntity.ok(categoryService.updateCategory(input,id));
    }

    @DeleteMapping("/category/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SuccessResponseDTO> deleteCategory(@PathVariable Long id){
        return ResponseEntity.ok(categoryService.deleteCategory(id));
    }
}
