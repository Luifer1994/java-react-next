package com.saas.main.modules.users.services;

import com.saas.main.modules.tenants.models.Tenant;
import com.saas.main.modules.tenants.repositories.TenantRepository;
import com.saas.main.modules.users.models.User;
import com.saas.main.modules.users.models.UserTenant;
import com.saas.main.modules.users.models.dto.UserRequestDTO;
import com.saas.main.modules.users.models.dto.UserResponseDTO;
import com.saas.main.modules.users.repositories.UserRepository;
import com.saas.main.modules.users.repositories.UserTenantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateUserService {

    private final UserRepository userRepository;
    private final TenantRepository tenantRepository;
    private final UserTenantRepository userTenantRepository;
    private final PasswordEncoder passwordEncoder;
    private final com.saas.main.modules.users.models.dto.UserMapper userMapper;
    private final com.saas.main.modules.users.models.dto.UserTenantMapper userTenantMapper;

    @Transactional
    public UserResponseDTO execute(UserRequestDTO request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already in use");
        }

        User user = userMapper.toEntity(request);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        
        user = userRepository.save(user);

        if (request.getTenantId() != null) {
            if (!tenantRepository.existsById(request.getTenantId())) {
                throw new RuntimeException("Tenant not found");
            }
            
            UserTenant userTenant = userTenantMapper.toEntity(user.getId(), request.getTenantId());
            userTenantRepository.save(userTenant);
        }

        return userMapper.toDTO(user);
    }
}
