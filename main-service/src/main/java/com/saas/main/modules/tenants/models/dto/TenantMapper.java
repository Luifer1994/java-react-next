package com.saas.main.modules.tenants.models.dto;

import com.saas.main.modules.tenants.models.Tenant;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface TenantMapper {
    TenantMapper INSTANCE = Mappers.getMapper(TenantMapper.class);

    TenantResponseDTO toDTO(Tenant tenant);

    @org.mapstruct.Mapping(target = "id", ignore = true)
    @org.mapstruct.Mapping(target = "schemaPrefix", ignore = true)
    Tenant toEntity(TenantRequestDTO tenantRequestDTO);
}
