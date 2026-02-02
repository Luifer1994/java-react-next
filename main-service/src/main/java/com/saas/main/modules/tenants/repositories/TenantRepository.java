package com.saas.main.modules.tenants.repositories;

import com.saas.main.modules.tenants.models.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface TenantRepository extends JpaRepository<Tenant, UUID> {
}
