package com.yufiz.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "products")
@Data
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private Long productId;

    @Column(name = "source_platform", nullable = false)
    private String sourcePlatform;

    @Column(name = "source_product_id", nullable = false)
    private String sourceProductId;

    @Column(name = "source_url", columnDefinition = "TEXT", nullable = false)
    private String sourceUrl;

    @ManyToOne
    @JoinColumn(name = "shop_id")
    private Shop shop;

    @Column(name = "title_original", columnDefinition = "TEXT", nullable = false)
    private String titleOriginal;

    @Column(name = "title_translated", columnDefinition = "TEXT")
    private String titleTranslated;

    @Column(name = "price_cny", nullable = false)
    private Double priceCny;

    @Column(name = "fetched_at")
    private LocalDateTime fetchedAt = LocalDateTime.now();
}