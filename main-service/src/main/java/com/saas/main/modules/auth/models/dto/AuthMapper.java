package com.saas.main.modules.auth.models.dto;

import com.saas.main.modules.tenants.models.Tenant;
import com.saas.main.modules.tenants.models.dto.TenantMapper;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring", uses = {TenantMapper.class})
public interface AuthMapper {
    AuthMapper INSTANCE = Mappers.getMapper(AuthMapper.class);

    default ValidateEmailResponseDTO toValidateEmailResponse(List<Tenant> tenants) {
        if (tenants == null) {
            return null;
        }
        return ValidateEmailResponseDTO.builder()
                .tenants(toTenantResponseList(tenants))
                .build();
    }

    // This helper might be needed if I can't easily map List<Tenant> -> ValidateEmailResponseDTO field directly via annotation
    // due to it being a wrapper object around a list, not a direct list mapping.
    // Actually, I can rely on TenantMapper for the element mapping, but I need to call it.
    
    // Simpler approach: MapStruct can generate the list conversion.
    List<com.saas.main.modules.tenants.models.dto.TenantResponseDTO> toTenantResponseList(List<Tenant> tenants);

    default LoginResponseDTO toLoginResponse(String token) {
        return LoginResponseDTO.builder().token(token).build();
    }
}
