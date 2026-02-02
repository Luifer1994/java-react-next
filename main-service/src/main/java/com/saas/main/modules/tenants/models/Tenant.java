package com.saas.main.modules.tenants.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "tenants")
@Data
@NoArgsConstructor
public class Tenant {

    @Id
    private UUID id;

    private String name;

    private String schemaPrefix;

    private String documentNumber;

    private String email;
}
