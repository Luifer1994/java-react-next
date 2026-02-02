package com.saas.main.modules.products.services;

import com.saas.main.modules.products.models.Product;
import com.saas.main.modules.products.models.dto.ProductMapper;
import com.saas.main.modules.products.models.dto.ProductRequestDTO;
import com.saas.main.modules.products.models.dto.ProductResponseDTO;
import com.saas.main.modules.products.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Transactional
    public ProductResponseDTO execute(ProductRequestDTO requestDTO) {
        Product product = productMapper.toEntity(requestDTO);
        Product savedProduct = productRepository.save(product);
        return productMapper.toResponseDTO(savedProduct);
    }
}
