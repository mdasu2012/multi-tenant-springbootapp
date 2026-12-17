package com.example.Multi_Tenancy_SpringbootApp.components;

import com.example.Multi_Tenancy_SpringbootApp.config.TenantContext;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Locale;
import java.util.Set;

@Component
public class TenantFilter  extends OncePerRequestFilter {

    private final Set<String> allowedTenants =
            Set.of("HUMANA", "OTHER", "TEST");

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {

        String tenantId = request.getHeader("X-Tenant-ID");
        if (tenantId == null || tenantId.isBlank()) {
            response.sendError(400, "Tenant ID is required");
            return;
        }

        tenantId = tenantId.toUpperCase(Locale.ROOT);

        if (!allowedTenants.contains(tenantId)) {
            response.sendError(403, "Invalid tenant");
            return;
        }

        try{
            TenantContext.setTenantId(tenantId);
            filterChain.doFilter(request, response);
        }finally {
            TenantContext.clear();
        }

    }
}
