package com.ecommerce.ProductManagement.DTO;

import com.ecommerce.ProductManagement.validationSequence.AdvancesValidation;
import com.ecommerce.ProductManagement.validationSequence.BasicValidation;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AdminCreationRequestDTO {
    @NotBlank(message = "Email is required",groups = BasicValidation.class) @Email(message = "Enter valid email",groups = AdvancesValidation.class)
    private String email;
}
