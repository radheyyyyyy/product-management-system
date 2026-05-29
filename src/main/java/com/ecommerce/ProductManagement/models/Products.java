package com.ecommerce.ProductManagement.models;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SQLRestriction;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@SQLRestriction("is_deleted=false")
public class Products {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime created_At;
    @UpdateTimestamp
    private LocalDateTime updated_at;
    @Column(name = "is_deleted")
    @Builder.Default
    private Boolean isDeleted=false;
    private String name;
    private String description;
    private Long price;
    private Long stockQuantity;
    @ManyToMany(mappedBy = "productsList")
    @ToString.Exclude
    List<Categories> categoriesList;

    @OneToMany(mappedBy = "product",cascade = CascadeType.ALL,orphanRemoval = true,fetch = FetchType.EAGER)
    List<Variations> variationsList;

}
