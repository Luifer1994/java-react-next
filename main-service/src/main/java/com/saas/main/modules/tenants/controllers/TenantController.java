package com.saas.main.modules.tenants.controllers;

import com.saas.main.global.utils.HttpResponse;
import com.saas.main.modules.tenants.models.dto.TenantRequestDTO;
import com.saas.main.modules.tenants.models.dto.TenantResponseDTO;
import com.saas.main.modules.tenants.services.CreateTenantService;
import com.saas.main.modules.tenants.services.ListTenantService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.saas.main.global.validation.ValidationGroups;
import org.springframework.validation.annotation.Validated;

@RestController
@RequestMapping("/api/main/tenants")
@RequiredArgsConstructor
public class TenantController {

    private final CreateTenantService createTenantService;
    private final ListTenantService listTenantService;

    @PostMapping
    public ResponseEntity<Object> createTenant(
            @RequestBody @Validated(ValidationGroups.OnCreate.class) TenantRequestDTO request) {
        TenantResponseDTO response = createTenantService.execute(request);
        return HttpResponse.send("Tenant created successfully", HttpStatus.CREATED, response);
    }

    @GetMapping
    public ResponseEntity<Object> listTenants() {
        List<TenantResponseDTO> response = listTenantService.execute();
        return HttpResponse.send("Tenants retrieved successfully", HttpStatus.OK, response);
    }
}
