package com.ecommerce.ProductManagement.Controller;

import com.ecommerce.ProductManagement.DTO.AuthRequestDTO;
import com.ecommerce.ProductManagement.DTO.AuthResponseDTO;
import com.ecommerce.ProductManagement.service.AuthService;
import com.ecommerce.ProductManagement.validationSequence.ValidationSequence;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;
    public AuthController(AuthService authService){
        this.authService=authService;
    }
    @PostMapping("/register")
    public ResponseEntity<AuthResponseDTO> register(@RequestBody @Validated(ValidationSequence.class) AuthRequestDTO input){
        return authService.register(input);
    }
    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@RequestBody @Validated(ValidationSequence.class) AuthRequestDTO input){
        return authService.login(input);
    }
}
