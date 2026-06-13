package com.yufiz.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "shops")
@Data
public class Shop {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "shop_id")
    private Long shopId;

    @Column(name = "source_platform", nullable = false)
    private String sourcePlatform;

    @Column(name = "source_shop_id", nullable = false)
    private String sourceShopId;

    @Column(name = "shop_name", nullable = false)
    private String shopName;

    @Column(name = "trust_level", nullable = false)
    private String trustLevel;

    @Column(name = "is_third_party_inspected")
    private Boolean isThirdPartyInspected = false;

    @Column(name = "rating_score")
    private Double ratingScore;

    @Column(name = "last_synced_at")
    private LocalDateTime lastSyncedAt = LocalDateTime.now();
}