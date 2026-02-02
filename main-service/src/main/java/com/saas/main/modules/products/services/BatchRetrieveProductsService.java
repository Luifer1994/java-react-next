package com.saas.main.modules.products.services;

import com.saas.main.modules.products.models.dto.ProductMapper;
import com.saas.main.modules.products.models.dto.ProductResponseDTO;
import com.saas.main.modules.products.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BatchRetrieveProductsService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Transactional(readOnly = true)
    public List<ProductResponseDTO> execute(List<UUID> ids) {
        return productRepository.findAllById(ids).stream()
                .map(productMapper::toResponseDTO)
                .collect(Collectors.toList());
    }
}
