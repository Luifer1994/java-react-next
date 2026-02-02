package com.saas.main.modules.tenants.models.dto;

import com.saas.main.global.validation.UniqueValue;
import com.saas.main.global.validation.ValidationGroups;
import com.saas.main.modules.tenants.models.Tenant;
import com.saas.main.modules.users.models.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TenantRequestDTO {

    @NotBlank(message = "Tenant name is required", groups = {ValidationGroups.OnCreate.class})
    private String name;

    @NotBlank(message = "Email is required", groups = {ValidationGroups.OnCreate.class})
    @Email(message = "Invalid email format", groups = {ValidationGroups.OnCreate.class})
    @UniqueValue(entityClass = Tenant.class, field = "email", message = "Tenant email already exists", groups = ValidationGroups.OnCreate.class)
    @UniqueValue(entityClass = User.class, field = "email", message = "User email already exists", groups = ValidationGroups.OnCreate.class)
    private String email;

    @NotBlank(message = "Document number is required", groups = {ValidationGroups.OnCreate.class})
    @UniqueValue(entityClass = Tenant.class, field = "documentNumber", message = "Document number already exists", groups = ValidationGroups.OnCreate.class)
    private String documentNumber;
}
