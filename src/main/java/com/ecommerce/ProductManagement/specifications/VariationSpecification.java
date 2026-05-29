package com.ecommerce.ProductManagement.specifications;

import com.ecommerce.ProductManagement.models.Variations;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;


public class VariationSpecification {

    public static Specification<Variations> withFilters(Map<String,String> filters){
        return (root,query,cb)->{
            List<Predicate> predicates=new ArrayList<>();
            filters.forEach((key,value)->{
                if(!value.isBlank()){
                    switch (key){
                        case "color": {
                            predicates.add(cb.like(root.get("color"), "%" + value + "%"));
                            break;
                        }
                        case "size": {
                            predicates.add(cb.equal(root.get("size"), value.toUpperCase()));
                            break;
                        }
                    }
                }
            });
            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
