package com.saas.tenant.modules.locations.repositories;

import com.saas.tenant.modules.locations.models.LocationProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface LocationProductRepository extends JpaRepository<LocationProduct, UUID> {
    
    @Query("SELECT lp.productId FROM LocationProduct lp")
    List<UUID> findAllProductIds();

    @Query("SELECT lp.productId FROM LocationProduct lp WHERE lp.locationId = :locationId")
    List<UUID> findAllProductIdsByLocationId(@Param("locationId") UUID locationId);
}
