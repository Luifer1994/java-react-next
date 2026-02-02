package com.saas.main.modules.tenants.services;

import com.saas.main.modules.tenants.clients.TenantClient;
import com.saas.main.modules.tenants.models.Tenant;
import com.saas.main.modules.tenants.repositories.TenantRepository;
import com.saas.main.modules.users.models.User;
import com.saas.main.modules.users.models.UserTenant;
import com.saas.main.modules.users.repositories.UserRepository;
import com.saas.main.modules.users.repositories.UserTenantRepository;
import com.saas.main.modules.tenants.models.dto.TenantMapper;
import com.saas.main.modules.tenants.models.dto.TenantRequestDTO;
import com.saas.main.modules.tenants.models.dto.TenantResponseDTO;
import com.saas.main.modules.users.models.dto.UserMapper;
import com.saas.main.modules.users.models.dto.UserTenantMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class CreateTenantService {

    private final TenantRepository tenantRepository;
    private final UserRepository userRepository;
    private final UserTenantRepository userTenantRepository;
    private final TenantClient tenantClient;
    private final PasswordEncoder passwordEncoder;
    private final TenantMapper tenantMapper;
    private final UserMapper userMapper;
    private final UserTenantMapper userTenantMapper;

    @Transactional
    public TenantResponseDTO execute(TenantRequestDTO request) {
        Tenant tenant = tenantMapper.toEntity(request);
        try {
            // 1. Create Tenant
            tenant.setId(UUID.randomUUID());
            tenant.setSchemaPrefix("tenant_" + tenant.getId().toString().replace("-", "_"));
            tenant = tenantRepository.saveAndFlush(tenant);

            // 2. Call Tenant Service to init schema
            tenantClient.initTenantSchema(tenant.getSchemaPrefix());

            // 3. Create Admin User (if not exists)
            final Tenant finalTenant = tenant;
            User user = userRepository.findByEmail(request.getEmail()).orElseGet(() -> {
                User newUser = userMapper.toAdminUser(request);
                newUser.setPassword(passwordEncoder.encode(request.getDocumentNumber()));
                newUser.setRole(User.Role.ADMIN_TENANT);
                return userRepository.saveAndFlush(newUser);
            });

            // 4. Link User to Tenant
            UserTenant userTenant = userTenantMapper.toEntity(user.getId(), finalTenant.getId());
            userTenantRepository.saveAndFlush(userTenant);

            return tenantMapper.toDTO(finalTenant);
        } catch (Exception e) {
            log.error("Error creating tenant: {}", e.getMessage());
            try {
                tenantClient.deleteTenantSchema(tenant.getSchemaPrefix());
            } catch (Exception ex) {
                log.warn("Failed to cleanup schema for tenant {}: {}", tenant.getSchemaPrefix(), ex.getMessage());
            }
            throw e;
        }
    }
}
