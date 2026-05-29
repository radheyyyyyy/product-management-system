package com.ecommerce.ProductManagement.service;

import com.ecommerce.ProductManagement.DTO.ProductDTO;
import com.ecommerce.ProductManagement.Mapper.ProductMapper;
import com.ecommerce.ProductManagement.Repository.VariationRepository;
import com.ecommerce.ProductManagement.models.Variations;
import com.ecommerce.ProductManagement.specifications.VariationSpecification;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class VariationService {
    private final VariationRepository variationRepository;
    private final ProductMapper productMapper;
    public VariationService(VariationRepository variationRepository,ProductMapper productMapper){
        this.variationRepository=variationRepository;
        this.productMapper=productMapper;
    }

    public List<ProductDTO> getVariations(Map<String,String> filters){
        Specification<Variations> specs= VariationSpecification.withFilters(filters);
        return variationRepository.findAll(specs).stream().map(variant->productMapper.toDTO(variant.getProduct())).toList();

    }
}
