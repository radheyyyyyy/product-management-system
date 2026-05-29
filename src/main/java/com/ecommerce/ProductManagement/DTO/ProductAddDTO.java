package com.ecommerce.ProductManagement.DTO;

import com.ecommerce.ProductManagement.models.Variations;
import com.ecommerce.ProductManagement.validationSequence.AdvancesValidation;
import com.ecommerce.ProductManagement.validationSequence.BasicValidation;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductAddDTO {
    @NotBlank(message = "Product name is required", groups = BasicValidation.class) @Size(min = 2,message = "Enter name more than or equal to 2 characters",groups = AdvancesValidation.class)
    private String name;
    @NotBlank(message = "Product description is required",groups = BasicValidation.class) @Size(min = 2,message = "Enter description more than 2 characters",groups = AdvancesValidation.class)
    private String description;
    @NotNull(message = "product price is required",groups = BasicValidation.class)
    @PositiveOrZero(message = "price cannot be negative",groups = AdvancesValidation.class)
    private Long price;
    @NotNull(message = "stock quantity is required",groups = BasicValidation.class)
    @PositiveOrZero(message = "stock quantity cannot be negative",groups = AdvancesValidation.class)
    private Long stockQuantity;
    @NotNull(message = "add least one category to add product",groups = BasicValidation.class)
    private List<Long> categories;
    private List<Variations> variationsList;
}
