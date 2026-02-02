package com.saas.tenant.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.List;
import java.util.UUID;

@FeignClient(name = "main-service", url = "${main-service.url:http://main-service:8081}")
public interface ProductClient {

    @PostMapping("/api/main/products/batch")
    Object getProductsByIds(@RequestBody List<UUID> ids);
}
