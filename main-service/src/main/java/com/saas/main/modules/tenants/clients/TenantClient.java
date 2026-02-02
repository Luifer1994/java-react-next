package com.saas.main.modules.tenants.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@FeignClient(name = "tenant-service-internal", url = "http://tenant-service:8082")
public interface TenantClient {

    @PostMapping("/internal/tenants/init")
    void initTenantSchema(@RequestParam("schema") String schema);

    @DeleteMapping("/internal/tenants/delete")
    void deleteTenantSchema(@RequestParam("schema") String schema);

    @PostMapping("/api/tenant/locations/{locationId}/products")
    void assignProductsToLocation(@PathVariable("locationId") UUID locationId,
                                  @RequestBody Map<String, List<UUID>> body,
                                  @RequestParam("schema") String schema);

    @GetMapping("/api/tenant/locations")
    Object getLocations(@RequestParam("schema") String schema);
}
