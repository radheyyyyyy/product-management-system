package com.ecommerce.ProductManagement.models;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SQLRestriction;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@SQLRestriction("is_deleted=false")
public class Categories {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime created_At;
    @UpdateTimestamp
    private LocalDateTime updated_at;
    @Builder.Default
    @Column(name = "is_deleted")
    private Boolean isDeleted=false;

    private String name;
    private String description;

    @ManyToOne
    @JoinColumn(name = "parent_id")
    @ToString.Exclude
    private Categories parentCategory;

    @OneToMany(mappedBy = "parentCategory", cascade = CascadeType.ALL)
    @ToString.Exclude
    @Builder.Default
    private List<Categories> childrenCategory = new ArrayList<>();

    @ManyToMany
    @ToString.Exclude
    @JoinTable(
            name = "categories_products",
            joinColumns = @JoinColumn(name = "category_id"),
            inverseJoinColumns = @JoinColumn(name = "product_id")
    )
    List<Products> productsList;
}
