package com.saas.main.modules.auth.services;

import com.saas.main.modules.auth.models.dto.AuthMapper;
import com.saas.main.modules.auth.models.dto.LoginRequestDTO;
import com.saas.main.modules.auth.models.dto.LoginResponseDTO;
import com.saas.main.global.exceptions.ResourceNotFoundException;
import com.saas.main.modules.users.models.User;
import com.saas.main.modules.users.models.UserTenant;
import com.saas.main.modules.users.repositories.UserRepository;
import com.saas.main.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LoginService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthMapper authMapper;

    @Transactional(readOnly = true)
    public LoginResponseDTO execute(LoginRequestDTO request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new AccessDeniedException("Invalid password");
        }

        List<String> tenantIds = user.getTenants().stream()
                .map(UserTenant::getTenantId)
                .map(UUID::toString)
                .collect(Collectors.toList());

        String currentTenant = request.getTenantId() != null ? request.getTenantId() : (tenantIds.isEmpty() ? null : tenantIds.get(0));

        if (request.getTenantId() != null && !tenantIds.contains(request.getTenantId())) {
             throw new AccessDeniedException("User does not belong to this tenant");
        }

        String token = jwtService.generateToken(user.getEmail(), user.getRole().name(), tenantIds, currentTenant);

        return authMapper.toLoginResponse(token);
    }
}
