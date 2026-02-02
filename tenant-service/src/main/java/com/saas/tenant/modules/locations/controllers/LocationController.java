package com.saas.tenant.modules.locations.controllers;

import com.saas.tenant.modules.locations.models.Location;
import com.saas.tenant.modules.locations.models.dto.LocationRequestDTO;
import com.saas.tenant.modules.locations.services.AssignProductToLocationService;
import com.saas.tenant.modules.locations.services.CreateLocationService;
import com.saas.tenant.modules.locations.services.GetLocationsService;
import com.saas.tenant.modules.locations.models.dto.LocationResponseDTO;
import com.saas.tenant.global.utils.HttpResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tenant/locations")
@RequiredArgsConstructor
public class LocationController {

    private final CreateLocationService createLocationService;
    private final AssignProductToLocationService assignProductToLocationService;
    private final GetLocationsService getLocationsService;

    @PostMapping
    public ResponseEntity<Object> create(@RequestBody LocationRequestDTO request) {
        Location location = createLocationService.execute(request);
        return HttpResponse.send("Location created successfully", HttpStatus.CREATED, location);
    }

    @GetMapping
    public ResponseEntity<Object> list() {
        List<LocationResponseDTO> response = getLocationsService.execute();
        return HttpResponse.send("Locations retrieved successfully", HttpStatus.OK, response);
    }

    @PostMapping("/{id}/products")
    public ResponseEntity<Object> assignProducts(@PathVariable UUID id, @RequestBody Map<String, List<UUID>> body) {
        List<UUID> productIds = body.get("productIds");
        assignProductToLocationService.execute(id, productIds);
        return HttpResponse.send("Products assigned successfully to location", HttpStatus.OK);
    }
}
