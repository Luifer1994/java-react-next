package com.saas.main.modules.users.models;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.UUID;

@Entity
@Table(name = "users_tenants")
@IdClass(UserTenant.UserTenantId.class)
@Getter
@Setter
@EqualsAndHashCode
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserTenant {

    @Id
    @Column(name = "user_id")
    private UUID userId;

    @Id
    @Column(name = "tenant_id")
    private UUID tenantId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", insertable = false, updatable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tenant_id", insertable = false, updatable = false)
    private com.saas.main.modules.tenants.models.Tenant tenant;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UserTenantId implements Serializable {
        private UUID userId;
        private UUID tenantId;
    }
}
