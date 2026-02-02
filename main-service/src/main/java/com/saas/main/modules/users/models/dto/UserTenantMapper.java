package com.saas.main.modules.users.models.dto;

import com.saas.main.modules.users.models.UserTenant;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import java.util.UUID;

@Mapper(componentModel = "spring")
public interface UserTenantMapper {
    UserTenantMapper INSTANCE = Mappers.getMapper(UserTenantMapper.class);

    @Mapping(target = "tenantName", source = "tenant.name")
    UserTenantResponseDTO toDTO(UserTenant userTenant);

    @Mapping(target = "user", ignore = true)
    @Mapping(target = "tenant", ignore = true)
    UserTenant toEntity(UUID userId, UUID tenantId);
}
