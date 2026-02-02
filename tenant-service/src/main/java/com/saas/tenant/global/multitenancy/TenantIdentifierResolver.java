package com.saas.tenant.global.multitenancy;

import org.hibernate.context.spi.CurrentTenantIdentifierResolver;
import org.springframework.stereotype.Component;

@Component
public class TenantIdentifierResolver implements CurrentTenantIdentifierResolver {

    @Override
    public String resolveCurrentTenantIdentifier() {
        String tenantId = TenantContext.getTenantId();
        if (tenantId == null) {
            return "public";
        }

        // Si ya tiene el prefijo tenant_, retornamos tal cual (caso llamadas internas con schema param)
        if (tenantId.startsWith("tenant_")) {
            return tenantId;
        }

        // Si es un UUID, lo formateamos al estándar de esquema
        try {
            java.util.UUID uuid = java.util.UUID.fromString(tenantId);
            return "tenant_" + uuid.toString().replace("-", "_");
        } catch (IllegalArgumentException e) {
            // Si no es UUID ni tiene prefijo, retornamos tal cual (o default a public si preferimos seguridad)
            return tenantId;
        }
    }

    @Override
    public boolean validateExistingCurrentSessions() {
        return true;
    }
}
