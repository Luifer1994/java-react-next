package com.saas.main.modules.products.repositories;

import com.saas.main.modules.products.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, UUID> {
    long countByIdIn(List<UUID> ids);
}
