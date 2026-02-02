package com.saas.tenant.modules.locations.models;

import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

@Entity
@Table(name = "location_products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LocationProduct {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(name = "location_id", nullable = false)
    private UUID locationId;

    @Column(name = "product_id", nullable = false)
    private UUID productId;
}
