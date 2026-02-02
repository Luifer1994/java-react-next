package com.saas.main.modules.tenants.services;

import com.saas.main.modules.tenants.models.dto.TenantMapper;
import com.saas.main.modules.tenants.models.dto.TenantResponseDTO;
import com.saas.main.modules.tenants.repositories.TenantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ListTenantService {

    private final TenantRepository tenantRepository;
    private final TenantMapper tenantMapper;

    @Transactional(readOnly = true)
    public List<TenantResponseDTO> execute() {
        return tenantRepository.findAll().stream()
                .map(tenantMapper::toDTO)
                .collect(Collectors.toList());
    }
}
