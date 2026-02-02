package com.saas.main.modules.tenants.models.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TenantResponseDTO {
    private UUID id;
    private String name;
    private String email;
    private String schemaPrefix;
    private String documentNumber;
}
