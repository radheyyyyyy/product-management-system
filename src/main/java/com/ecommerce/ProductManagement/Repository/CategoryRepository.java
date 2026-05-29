package com.ecommerce.ProductManagement.Repository;

import com.ecommerce.ProductManagement.models.Categories;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Categories,Long> {
    Optional<Categories> findByName(String name);
}
