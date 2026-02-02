package com.saas.tenant.modules.locations.models.dto;

import com.saas.tenant.modules.locations.models.Location;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface LocationMapper {
    LocationMapper INSTANCE = Mappers.getMapper(LocationMapper.class);

    LocationResponseDTO toDTO(Location location);
    List<LocationResponseDTO> toDTOList(List<Location> locations);
}
