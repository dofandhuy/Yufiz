package com.yufiz.repository;

import com.yufiz.entity.Shop;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface ShopRepository extends JpaRepository<Shop, Long> {
    Optional<Shop> findBySourcePlatformAndSourceShopId(String sourcePlatform, String sourceShopId);
}