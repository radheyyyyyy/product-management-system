package com.ecommerce.ProductManagement.DTO;

import com.ecommerce.ProductManagement.validationSequence.AdvancesValidation;
import com.ecommerce.ProductManagement.validationSequence.BasicValidation;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddCategoryDTO {
    @NotBlank(message = "Category name is required",groups = BasicValidation.class)  @Size(min = 2,max = 100,message = "Category name can be between 2-100 length",groups = AdvancesValidation.class)
    private String name;
    @NotBlank( message = "Category description is required",groups = BasicValidation.class) @Size(min=2, message = "Category description is too short",groups = AdvancesValidation.class)
    private String description;
    private Long parentCategory;
}
