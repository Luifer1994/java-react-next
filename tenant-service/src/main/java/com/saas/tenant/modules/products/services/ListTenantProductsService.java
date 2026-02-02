package com.saas.tenant.modules.products.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.saas.tenant.clients.ProductClient;
import com.saas.tenant.modules.locations.repositories.LocationProductRepository;
import com.saas.tenant.modules.products.models.dto.ProductResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ListTenantProductsService {

    private final LocationProductRepository locationProductRepository;
    private final ProductClient productClient;
    private final com.fasterxml.jackson.databind.ObjectMapper objectMapper;

    @Transactional(readOnly = true)
    public List<ProductResponseDTO> execute(UUID locationId) {
        List<UUID> productIds;
        
        if (locationId != null) {
            productIds = locationProductRepository.findAllProductIdsByLocationId(locationId);
        } else {
            productIds = locationProductRepository.findAllProductIds();
        }
        
        if (productIds.isEmpty()) {
            return List.of();
        }

        Object response = productClient.getProductsByIds(productIds);
        
        if (response instanceof java.util.Map) {
            java.util.Map<?, ?> map = (java.util.Map<?, ?>) response;
            Object data = map.get("data");
            return objectMapper.convertValue(data, new TypeReference<List<ProductResponseDTO>>() {});
        }
        
        throw new RuntimeException("Unexpected response format from main-service");
    }
}
