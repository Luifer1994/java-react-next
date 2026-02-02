package com.saas.main.modules.tenants.controllers;

import com.saas.main.global.utils.HttpResponse;
import com.saas.main.modules.tenants.models.dto.AssignProductsRequestDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

import java.util.UUID;

@RestController
@RequestMapping("/api/main/tenants")
@RequiredArgsConstructor
public class TenantManagementController {

    private final com.saas.main.modules.tenants.services.AssignProductsToTenantLocationService assignProductsToTenantLocationService;
    private final com.saas.main.modules.tenants.services.ListTenantLocationsService listTenantLocationsService;

    @PostMapping("/{tenantId}/locations/{locationId}/products")
    public ResponseEntity<Object> assignProductsToLocation(
            @PathVariable UUID tenantId,
            @PathVariable UUID locationId,
            @RequestBody @Valid AssignProductsRequestDTO request) {

        assignProductsToTenantLocationService.execute(tenantId, locationId, request);

        return HttpResponse.send("Products assigned successfully to tenant location", HttpStatus.OK);
    }

    @GetMapping("/{tenantId}/locations")
    public ResponseEntity<Object> listTenantLocations(@PathVariable UUID tenantId) {
        Object response = listTenantLocationsService.execute(tenantId);
        return HttpResponse.send("Locations retrieved successfully", HttpStatus.OK, response);
    }
}
