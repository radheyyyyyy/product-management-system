package com.ecommerce.ProductManagement.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SQLRestriction;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@SQLRestriction("is_deleted=false")
public class Variations {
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

    private String color;
    private String size;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Products product;
    @PrePersist
    public void prePersist() {
        if (isDeleted == null) isDeleted = false;
    }
}
