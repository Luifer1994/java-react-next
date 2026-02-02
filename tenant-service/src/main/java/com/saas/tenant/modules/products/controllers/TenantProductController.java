package com.saas.tenant.modules.products.controllers;

import com.saas.tenant.modules.products.models.dto.ProductResponseDTO;
import com.saas.tenant.modules.products.services.ListTenantProductsService;
import com.saas.tenant.global.utils.HttpResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import org.springframework.web.bind.annotation.RequestParam;
import java.util.UUID;

@RestController
@RequestMapping("/api/tenant/products")
@RequiredArgsConstructor
public class TenantProductController {

    private final ListTenantProductsService listTenantProductsService;

    @GetMapping
    public ResponseEntity<Object> list(@RequestParam(required = false) UUID locationId) {
        List<ProductResponseDTO> response = listTenantProductsService.execute(locationId);
        return HttpResponse.send("Products retrieved successfully", HttpStatus.OK, response);
    }
}
