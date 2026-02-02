package com.saas.tenant.modules.locations.services;

import com.saas.tenant.modules.locations.models.Location;
import com.saas.tenant.modules.locations.models.LocationProduct;
import com.saas.tenant.modules.locations.repositories.LocationProductRepository;
import com.saas.tenant.modules.locations.repositories.LocationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AssignProductToLocationService {

    private final LocationRepository locationRepository;
    private final LocationProductRepository locationProductRepository;

    @Transactional
    public void execute(UUID locationId, List<UUID> productIds) {
        Location location = locationRepository.findById(locationId)
                .orElseThrow(() -> new RuntimeException("Location not found"));

        List<LocationProduct> assignments = productIds.stream()
                .map(productId -> LocationProduct.builder()
                        .locationId(location.getId())
                        .productId(productId)
                        .build())
                .collect(java.util.stream.Collectors.toList());

        locationProductRepository.saveAll(assignments);
    }
}
