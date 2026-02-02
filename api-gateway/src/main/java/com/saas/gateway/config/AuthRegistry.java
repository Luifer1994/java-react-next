package com.saas.gateway.config;

import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

@Component
public class AuthRegistry {

    private final List<AuthRule> rules = new ArrayList<>();
    private final AntPathMatcher pathMatcher = new AntPathMatcher();

    public AuthRegistry() {
        // Define Rules Here
        
        // Gestión de Inquilinos
        addRule("/api/main/tenants", "POST", "SUPER_ADMIN");
        addRule("/api/main/tenants", "GET", "SUPER_ADMIN");
        
        // Gestión de Usuarios
        addRule("/api/main/users", "POST", "SUPER_ADMIN");
        
        // Gestión de Productos
        addRule("/api/main/products", "POST", "SUPER_ADMIN");
        
        // Gestión de Productos de Inquilinos (Asignación de Productos vía Main Service)
        addRule("/api/main/tenants/**", "POST", "SUPER_ADMIN");
        addRule("/api/main/tenants/**", "GET", "SUPER_ADMIN"); // Permitir listar locations via main-service
        
        // Gestión de Productos de Inquilinos y Locations (Acceso directo vía Tenant Service)
        // Permitimos tanto a SUPER_ADMIN como a ADMIN_TENANT
        addRule("/api/tenant/locations/**", "POST", "SUPER_ADMIN", "ADMIN_TENANT");
        addRule("/api/tenant/locations/**", "GET", "SUPER_ADMIN", "ADMIN_TENANT");
        addRule("/api/tenant/products/**", "GET", "SUPER_ADMIN", "ADMIN_TENANT");
    }

    private void addRule(String path, String method, String... roles) {
        rules.add(new AuthRule(path, method, Arrays.asList(roles)));
    }

    public List<String> getAllowedRoles(String path, String method) {
        for (AuthRule rule : rules) {
            if (rule.method.equalsIgnoreCase(method) && 
               (pathMatcher.match(rule.path, path) || pathMatcher.match(rule.path + "/", path))) {
                return rule.allowedRoles;
            }
        }
        return new ArrayList<>(); // Retorna lista vacía si no hay regla explícita (denegar por defecto)
    }

    private record AuthRule(String path, String method, List<String> allowedRoles) {}
}
