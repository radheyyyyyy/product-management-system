package com.ecommerce.ProductManagement.Controller;

import com.ecommerce.ProductManagement.DTO.ProductDTO;
import com.ecommerce.ProductManagement.service.VariationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class VariantController {
    private final VariationService variationService;

    public VariantController(VariationService variationService){
        this.variationService=variationService;
    }

    @GetMapping("/variant")
    public ResponseEntity<List<ProductDTO>> getVariations(@RequestParam  Map<String,String> filters){
        return ResponseEntity.ok(variationService.getVariations(filters));
    }
}
