package com.ecommerce.ProductManagement.Mapper;
import com.ecommerce.ProductManagement.DTO.ProductAddDTO;
import com.ecommerce.ProductManagement.DTO.ProductDTO;
import com.ecommerce.ProductManagement.DTO.VariationDTO;
import com.ecommerce.ProductManagement.models.Categories;
import com.ecommerce.ProductManagement.models.Products;
import com.ecommerce.ProductManagement.models.Variations;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    @Mapping(target = "categoriesList",source = "categoriesList")
    @Mapping(target = "variations", source = "variationsList")
    ProductDTO toDTO(Products p);
    Products toEntity(ProductAddDTO productAddDTO);
    default Long mapCategoryToLong(Categories category) {
        return category != null ? category.getId() : null;
    }
    default VariationDTO mapVariationToVariationDTO(Variations var){
        return new VariationDTO(var.getSize(),var.getColor());
    }
}


//@Component
//public class ProductMapper {
//    public List<ProductDTO> toDTO(Page<Products> products){
//        return products.stream()
//                .map(product -> new ProductDTO(
//                        product.getId(),
//                        product.getName(),
//                        product.getDescription(),
//                        product.getPrice(),
//                        product.getStockQuantity(),
//                        product.getCategoriesList()
//                                .stream()
//                                .map(Categories::getName)
//                                .collect(Collectors.toList())
//                ))
//                .collect(Collectors.toList());
//    }
//
//    public Products toEntity(ProductAddDTO productDTO){
//        return Products.builder().price(productDTO.getPrice()).name(productDTO.getName()).description(productDTO.getDescription()).stockQuantity(productDTO.getStockQuantity()).build();
//    }
//}
