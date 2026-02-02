package com.saas.main.modules.tenants.models.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import java.util.UUID;
import lombok.Data;

@Data
public class AssignProductsRequestDTO {
    @NotNull(message = "Product IDs cannot be null")
    @NotEmpty(message = "Product IDs list cannot be empty")
    private List<UUID> productIds;
}
