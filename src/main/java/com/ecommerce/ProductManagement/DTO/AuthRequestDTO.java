package com.ecommerce.ProductManagement.DTO;

import com.ecommerce.ProductManagement.Enums.Role;
import com.ecommerce.ProductManagement.validationSequence.AdvancesValidation;
import com.ecommerce.ProductManagement.validationSequence.BasicValidation;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthRequestDTO {
    @NotBlank(message = "Email is required") @Email(message = "Enter valid email")
    private String email;
    @NotBlank(message = "password is required",groups = BasicValidation.class) @Size(min = 4,max = 30,message = "Enter password of length between 4-30",groups = AdvancesValidation.class)
    private String password;
}
