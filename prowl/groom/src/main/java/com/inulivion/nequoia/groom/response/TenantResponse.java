package com.inulivion.nequoia.groom.response;

import com.inulivion.nequoia.knead.entity.Tenant;
import com.inulivion.nequoia.knead.enums.TenantEnv;

public record TenantResponse(String id, String name, TenantEnv environment) {

    public static TenantResponse from(Tenant tenant) {
        return new TenantResponse(tenant.getId(), tenant.getName(), tenant.getEnvironment());
    }
}
