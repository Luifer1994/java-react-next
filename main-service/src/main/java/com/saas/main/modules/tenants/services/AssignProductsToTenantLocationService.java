package com.saas.main.modules.tenants.services;

import com.saas.main.modules.tenants.clients.TenantClient;
import com.saas.main.modules.tenants.models.dto.AssignProductsRequestDTO;
import com.saas.main.modules.tenants.models.Tenant;
import com.saas.main.modules.tenants.repositories.TenantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AssignProductsToTenantLocationService {

    private final TenantRepository tenantRepository;
    private final TenantClient tenantClient;
    private final com.saas.main.modules.products.repositories.ProductRepository productRepository;

    public void execute(UUID tenantId, UUID locationId, AssignProductsRequestDTO request) {
        Tenant tenant = tenantRepository.findById(tenantId)
                .orElseThrow(() -> new RuntimeException("Tenant not found"));

        List<UUID> productIds = request.getProductIds();
        Long count = productRepository.countByIdIn(productIds);

        if (count != productIds.size()) {
            throw new RuntimeException("One or more products not found");
        }

        String schema = tenant.getSchemaPrefix();

        Map<String, List<UUID>> body = Map.of("productIds", productIds);
        tenantClient.assignProductsToLocation(locationId, body, schema);
    }
}
