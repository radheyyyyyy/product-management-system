package com.ecommerce.ProductManagement.DTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {
    private Long id;
    private String name;
    private String description;
    private Long price;
    private Long stockQuantity;

    private List<Long> categoriesList;
    private List<VariationDTO> variations;
}
