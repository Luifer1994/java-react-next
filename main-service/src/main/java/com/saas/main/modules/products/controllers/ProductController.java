package com.saas.main.modules.products.controllers;

import com.saas.main.global.utils.HttpResponse;
import com.saas.main.modules.products.models.dto.ProductRequestDTO;
import com.saas.main.modules.products.models.dto.ProductResponseDTO;
import com.saas.main.modules.products.services.CreateProductService;
import com.saas.main.modules.products.services.ListProductsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/main/products")
@RequiredArgsConstructor
public class ProductController {

    private final CreateProductService createProductService;
    private final ListProductsService listProductsService;

    @PostMapping
    public ResponseEntity<Object> create(@Valid @RequestBody ProductRequestDTO requestDTO) {
        ProductResponseDTO response = createProductService.execute(requestDTO);
        return HttpResponse.send("Product created successfully", HttpStatus.CREATED, response);
    }

    @GetMapping
    public ResponseEntity<Object> list() {
        return HttpResponse.send("Products retrieved successfully", HttpStatus.OK, listProductsService.execute());
    }

    private final com.saas.main.modules.products.services.BatchRetrieveProductsService batchRetrieveProductsService;

    @PostMapping("/batch")
    public ResponseEntity<Object> batchRetrieve(@RequestBody List<java.util.UUID> ids) {
        return HttpResponse.send("Products retrieved successfully", HttpStatus.OK, batchRetrieveProductsService.execute(ids));
    }
}
