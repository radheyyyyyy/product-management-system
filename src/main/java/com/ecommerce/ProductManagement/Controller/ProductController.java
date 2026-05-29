package com.ecommerce.ProductManagement.Controller;

import com.ecommerce.ProductManagement.DTO.ProductAddDTO;
import com.ecommerce.ProductManagement.DTO.ProductDTO;
import com.ecommerce.ProductManagement.DTO.SuccessResponseDTO;
import com.ecommerce.ProductManagement.service.ProductService;
import com.ecommerce.ProductManagement.validationSequence.ValidationSequence;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {
    private final ProductService productService;
    public ProductController(ProductService productService){
        this.productService=productService;
    }
    @GetMapping("/products")
    public ResponseEntity<List<ProductDTO>> getProducts(@RequestParam(defaultValue = "1") int page, @RequestParam(defaultValue = "3") int size, @RequestParam(defaultValue = "name") String sortBy, @RequestParam(defaultValue = "ASC") String order, @RequestParam(defaultValue = "0") Long cat,@RequestParam(defaultValue = "0") int min,@RequestParam(defaultValue = "#{T(java.lang.Integer).MAX_VALUE}") int max){
        if(cat!=0)
        {
            return ResponseEntity.ok(productService.getProducts(page-1,size,sortBy,order,cat,min,max));
        }
        else return ResponseEntity.ok(productService.getProducts(page-1,size,sortBy,order,min,max));
    }
    @PutMapping("/product/update/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SuccessResponseDTO> updateProduct(@RequestBody @Validated(ValidationSequence.class) ProductAddDTO input, @PathVariable Long id){
        return ResponseEntity.ok(productService.updateProduct(input,id));
    }
    @PostMapping("/product/create")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SuccessResponseDTO> createProduct(@RequestBody @Validated(ValidationSequence.class) ProductAddDTO input){
        return ResponseEntity.ok(productService.createProduct(input));
    }
    @DeleteMapping("/product/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SuccessResponseDTO> deleteProduct(@PathVariable Long id){
        return ResponseEntity.ok(productService.deleteProduct(id));
    }
}
