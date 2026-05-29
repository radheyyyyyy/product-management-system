package com.ecommerce.ProductManagement.specifications;

import com.ecommerce.ProductManagement.models.Categories;
import com.ecommerce.ProductManagement.models.Products;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class ProductSpecification {
    public static Specification<Products> withFilters(Long categoryId, int min, int max){
        return (root,query,cb)->{
            List<Predicate> predicates = new ArrayList<>();

            if (categoryId != null) {
                Join<Products, Categories> categoryJoin = root.join("categoriesList");
                predicates.add(cb.equal(categoryJoin.get("id"), categoryId));
            }

            predicates.add(cb.greaterThanOrEqualTo(root.get("price"), min));
            predicates.add(cb.lessThanOrEqualTo(root.get("price"), max));

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
