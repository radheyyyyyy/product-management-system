package com.ecommerce.ProductManagement.Repository;

import com.ecommerce.ProductManagement.models.Variations;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface VariationRepository extends JpaRepository<Variations,Long>, JpaSpecificationExecutor<Variations> {
}
