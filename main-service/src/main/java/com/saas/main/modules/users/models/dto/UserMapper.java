package com.saas.main.modules.users.models.dto;

import com.saas.main.modules.tenants.models.dto.TenantRequestDTO;
import com.saas.main.modules.users.models.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring", uses = { UserTenantMapper.class })
public interface UserMapper {
    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    UserResponseDTO toDTO(User user);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "tenants", ignore = true)
    User toEntity(UserRequestDTO userRequestDTO);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "role", ignore = true)
    @Mapping(target = "tenants", ignore = true)
    @Mapping(target = "password", source = "documentNumber")
    User toAdminUser(TenantRequestDTO tenantRequestDTO);
}

