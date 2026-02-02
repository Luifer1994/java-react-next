package com.saas.tenant.modules.tenants.controllers;

import com.saas.tenant.global.utils.HttpResponse;
import com.saas.tenant.modules.tenants.services.InitSchemaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/internal/tenants")
@RequiredArgsConstructor
public class TenantController {

    private final InitSchemaService initSchemaService;

    @PostMapping("/init")
    public ResponseEntity<Object> initTenant(@RequestParam("schema") String schema) {
        initSchemaService.execute(schema);
        return HttpResponse.send("Tenant schema initialized", HttpStatus.CREATED);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<Object> deleteTenant(@RequestParam("schema") String schema) {
        initSchemaService.deleteSchema(schema);
        return HttpResponse.send("Tenant schema deleted", HttpStatus.OK);
    }
}
