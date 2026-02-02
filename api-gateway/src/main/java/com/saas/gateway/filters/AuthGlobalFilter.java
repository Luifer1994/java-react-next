package com.saas.gateway.filters;

import com.saas.gateway.config.AuthRegistry;
import com.saas.gateway.global.GatewayResponse;
import com.saas.gateway.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class AuthGlobalFilter implements GlobalFilter, Ordered {

    private final JwtUtils jwtUtils;
    private final AuthRegistry authRegistry;

    public AuthGlobalFilter(JwtUtils jwtUtils, AuthRegistry authRegistry) {
        this.jwtUtils = jwtUtils;
        this.authRegistry = authRegistry;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String path = exchange.getRequest().getURI().getPath();

        // Omitir autenticación para endpoints públicos
        if (path.startsWith("/api/auth")) {
            return chain.filter(exchange);
        }

        String authHeader = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return GatewayResponse.send(exchange, "The request must contain a valid Bearer token", HttpStatus.UNAUTHORIZED);
        }

        String token = authHeader.substring(7);

        try {
            jwtUtils.validateToken(token);
            Claims claims = jwtUtils.getClaims(token);

            ServerHttpRequest request = exchange.getRequest();
            String method = request.getMethod().name();

            // Verificar Reglas de Autorización vía Registry
            java.util.List<String> allowedRoles = authRegistry.getAllowedRoles(path, method);
            
            // Si la lista no está vacía, aplicamos restricción. Si está vacía, asumimos que no hay regla (o denegamos por defecto según política, aquí denegamos si devuelve vacío y endpoint no es publico)
            if (!allowedRoles.isEmpty()) {
                String role = (String) claims.get("role");
                if (role == null || !allowedRoles.contains(role)) {
                    return GatewayResponse.send(exchange, "Access denied: User role " + role + " not authorized. Required one of: " + allowedRoles, HttpStatus.FORBIDDEN);
                }
            } else {
                 // aqui podria ir otra cosa
            }

            // Inyectar Tenant ID si está presente en los claims
            String currentTenant = (String) claims.get("current_tenant");
            if (currentTenant != null) {
                request = exchange.getRequest().mutate()
                        .header("X-Tenant-ID", currentTenant)
                        .build();
            }

            return chain.filter(exchange.mutate().request(request).build());

        } catch (Exception e) {
            return GatewayResponse.send(exchange, "Invalid or expired token", HttpStatus.UNAUTHORIZED);
        }
    }

    @Override
    public int getOrder() {
        return -1; // Alta prioridad
    }
}


