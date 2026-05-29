package com.ecommerce.ProductManagement.service;

import com.ecommerce.ProductManagement.DTO.ProductAddDTO;
import com.ecommerce.ProductManagement.DTO.ProductDTO;
import com.ecommerce.ProductManagement.DTO.SuccessResponseDTO;
import com.ecommerce.ProductManagement.Mapper.ProductMapper;
import com.ecommerce.ProductManagement.Repository.CategoryRepository;
import com.ecommerce.ProductManagement.Repository.ProductsRepository;
import com.ecommerce.ProductManagement.exception.CategoryNotFound;
import com.ecommerce.ProductManagement.exception.ProductNotFound;
import com.ecommerce.ProductManagement.models.Categories;
import com.ecommerce.ProductManagement.models.Products;
import com.ecommerce.ProductManagement.models.Variations;
import com.ecommerce.ProductManagement.specifications.ProductSpecification;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {
    private final ProductsRepository productsRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;
    public ProductService(ProductsRepository productsRepository,ProductMapper productMapper,CategoryRepository categoryRepository){
        this.productsRepository=productsRepository;
        this.productMapper=productMapper;
        this.categoryRepository=categoryRepository;
    }
    public List<ProductDTO> getProducts(int page, int size, String sortBy,
                                        String order, Long cat, int min, int max) {
        Sort s = order.equalsIgnoreCase("ASC")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();
        Pageable p = PageRequest.of(page, size, s);

        return productsRepository
                .findAll(ProductSpecification.withFilters(cat, min, max), p)
                .stream()
                .map(productMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<ProductDTO> getProducts(int page,int size,String sortBy,String order,int min,int max){
        Sort s = order.equalsIgnoreCase("ASC") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable p= PageRequest.of(page,size, s);
        List<Products> productsList=productsRepository.findAll(p).stream().filter(product->(product.getPrice()>=min && product.getPrice()<=max)).toList();
        return productsList.stream().map(productMapper::toDTO).collect(Collectors.toList());
    }
    public SuccessResponseDTO createProduct(ProductAddDTO product){
        Products p=productMapper.toEntity(product);
        List<Categories> c=product.getCategories().stream().map(category->categoryRepository.findById(category).orElseThrow(()->new CategoryNotFound("Category not available. Contact admin"))).toList();
        p.setCategoriesList(c);
        for(Categories category:c){
            category.getProductsList().add(p);
        }
        if (p.getVariationsList() != null) {
            p.getVariationsList().forEach(variation -> variation.setProduct(p));
        }
        productsRepository.save(p);
        return new SuccessResponseDTO("Product added successfully",200);
    }

    public SuccessResponseDTO updateProduct(ProductAddDTO product, Long id) {
        Products p = productsRepository.findById(id)
                .orElseThrow(() -> new ProductNotFound("No product found"));
        p.setName(product.getName());
        p.setPrice(product.getPrice());
        p.setDescription(product.getDescription());
        p.setStockQuantity(product.getStockQuantity());

        for (Categories cat : new ArrayList<>(p.getCategoriesList())) {
            cat.getProductsList().remove(p);
        }
            p.getCategoriesList().clear();

        List<Categories> newCategories = product.getCategories().stream()
                .map(categoryName -> categoryRepository.findById(categoryName)
                        .orElseThrow(() -> new CategoryNotFound("Category not available. Contact admin")))
                .toList();
        for (Categories category : newCategories) {
            p.getCategoriesList().add(category);
            category.getProductsList().add(p);
        }
        productsRepository.save(p);
        return new SuccessResponseDTO("Product Updated Successfully", 200);
    }

    public SuccessResponseDTO deleteProduct(Long id){
        Products p=productsRepository.findById(id).orElseThrow(()->new ProductNotFound("No product found"));
        p.setIsDeleted(true);
        List<Variations> variationsList=p.getVariationsList();
        for(Variations v:variationsList){
            v.setIsDeleted(true);
        }
        productsRepository.save(p);
        return new SuccessResponseDTO("Product Deleted Successfully",200);
    }
}
