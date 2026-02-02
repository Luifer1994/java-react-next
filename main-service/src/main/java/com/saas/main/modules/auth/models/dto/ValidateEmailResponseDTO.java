package com.saas.main.modules.auth.models.dto;

import com.saas.main.modules.tenants.models.dto.TenantResponseDTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ValidateEmailResponseDTO {
    private List<TenantResponseDTO> tenants;
}
