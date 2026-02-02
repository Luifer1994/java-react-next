package com.saas.tenant.modules.locations.services;

import com.saas.tenant.modules.locations.models.Location;
import com.saas.tenant.modules.locations.models.dto.LocationRequestDTO;
import com.saas.tenant.modules.locations.repositories.LocationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateLocationService {

    private final LocationRepository locationRepository;

    @Transactional
    public Location execute(LocationRequestDTO request) {
        Location location = Location.builder()
                .name(request.getName())
                .build();
        return locationRepository.save(location);
    }
}
