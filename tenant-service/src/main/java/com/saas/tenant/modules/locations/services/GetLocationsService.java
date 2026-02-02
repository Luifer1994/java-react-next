package com.saas.tenant.modules.locations.services;

import com.saas.tenant.modules.locations.repositories.LocationRepository;
import com.saas.tenant.modules.locations.models.dto.LocationMapper;
import com.saas.tenant.modules.locations.models.dto.LocationResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetLocationsService {

    private final LocationRepository locationRepository;
    private final LocationMapper locationMapper;

    @Transactional(readOnly = true)
    public List<LocationResponseDTO> execute() {
        return locationMapper.toDTOList(locationRepository.findAll());
    }
}
