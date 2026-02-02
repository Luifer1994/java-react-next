package com.saas.tenant.global.multitenancy;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Component
@RequiredArgsConstructor
public class TenantInterceptor implements HandlerInterceptor {

    private final com.saas.tenant.global.utils.JwtUtils jwtUtils;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String tenantId = request.getHeader("X-Tenant-ID");
        if (tenantId != null && !tenantId.isBlank()) {
            TenantContext.setTenantId(tenantId);
        } else {
            // Try fallback to Authorization header
            String authHeader = request.getHeader("Authorization");
            if (authHeader != null && authHeader.startsWith("Bearer ")) {
                try {
                    String token = authHeader.substring(7);
                    String tenantIdFromToken = jwtUtils.getClaims(token).get("custom:tenant_id", String.class);
                    if (tenantIdFromToken != null) {
                        TenantContext.setTenantId(tenantIdFromToken);
                        return true;
                    }
                } catch (Exception e) {
                    // Ignore token parsing errors and fall through to next check
                }
            }

            String schemaParam = request.getParameter("schema");
            if (schemaParam != null && !schemaParam.isBlank()) {
                TenantContext.setTenantId(schemaParam);
            } else {
                throw new com.saas.tenant.global.exceptions.MissingTenantHeaderException("Missing required header: X-Tenant-ID");
            }
        }
        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) {
        TenantContext.clear();
    }
}
