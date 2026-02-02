package com.saas.main.modules.tenants.services;

import com.saas.main.modules.tenants.clients.TenantClient;
import com.saas.main.modules.tenants.models.Tenant;
import com.saas.main.modules.tenants.repositories.TenantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ListTenantLocationsService {

    private final TenantRepository tenantRepository;
    private final TenantClient tenantClient;

    public Object execute(UUID tenantId) {
        Tenant tenant = tenantRepository.findById(tenantId)
                .orElseThrow(() -> new RuntimeException("Tenant not found"));

        String schema = tenant.getSchemaPrefix();
        Object response = tenantClient.getLocations(schema);

        if (response instanceof Map) {
            Map<?, ?> responseMap = (Map<?, ?>) response;
            return responseMap.get("data");
        }

        return response;
    }
}
