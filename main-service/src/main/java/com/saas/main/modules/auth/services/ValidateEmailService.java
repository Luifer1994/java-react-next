package com.saas.main.modules.auth.services;

import com.saas.main.global.exceptions.ResourceNotFoundException;
import com.saas.main.modules.auth.models.dto.AuthMapper;
import com.saas.main.modules.auth.models.dto.ValidateEmailResponseDTO;
import com.saas.main.modules.tenants.models.Tenant;
import com.saas.main.modules.users.models.User;
import com.saas.main.modules.users.models.UserTenant;
import com.saas.main.modules.users.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ValidateEmailService {

    private final UserRepository userRepository;
    private final AuthMapper authMapper;

    @Transactional(readOnly = true)
    public ValidateEmailResponseDTO execute(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));

        List<Tenant> tenants = user.getTenants().stream()
                .map(UserTenant::getTenant)
                .collect(Collectors.toList());

        return authMapper.toValidateEmailResponse(tenants);
    }
}
