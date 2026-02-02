package com.saas.main.modules.users.repositories;

import com.saas.main.modules.users.models.UserTenant;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface UserTenantRepository extends JpaRepository<UserTenant, UserTenant.UserTenantId> {
    List<UserTenant> findByUserId(UUID userId);
}
