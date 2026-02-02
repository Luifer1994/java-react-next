package com.saas.main.modules.users.models.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserTenantResponseDTO {
    private UUID userId;
    private UUID tenantId;
    private String tenantName;
}
