package com.example.Multi_Tenancy_SpringbootApp.config;

import org.jspecify.annotations.Nullable;

public class TenantContext {

    private final static ThreadLocal<String> CURRENT_TENANT= new ThreadLocal<>();

    public static @Nullable Object getTenantId() {
        return CURRENT_TENANT.get();
    }

    public static void setTenantId(String tenantId) {
         CURRENT_TENANT.set(tenantId);
    }

    public static void clear() {
        CURRENT_TENANT.remove();
    }

}
