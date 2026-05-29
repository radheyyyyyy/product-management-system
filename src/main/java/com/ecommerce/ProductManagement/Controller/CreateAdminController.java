package com.ecommerce.ProductManagement.Controller;

import com.ecommerce.ProductManagement.DTO.AdminCreationRequestDTO;
import com.ecommerce.ProductManagement.DTO.SuccessResponseDTO;
import com.ecommerce.ProductManagement.service.AdminCreationService;
import com.ecommerce.ProductManagement.validationSequence.ValidationSequence;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CreateAdminController {
    private final AdminCreationService adminCreationService;
    public CreateAdminController(AdminCreationService adminCreationService){
        this.adminCreationService=adminCreationService;
    }
    @PostMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SuccessResponseDTO> createAdmin(@RequestBody @Validated(ValidationSequence.class) AdminCreationRequestDTO input){
        return ResponseEntity.ok(adminCreationService.createAdmin(input));
    }
}
