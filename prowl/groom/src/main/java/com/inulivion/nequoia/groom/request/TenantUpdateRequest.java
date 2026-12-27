package com.inulivion.nequoia.groom.request;

import com.inulivion.nequoia.knead.enums.TenantEnv;
import jakarta.validation.constraints.NotNull;

public record TenantUpdateRequest(

        @NotNull
        TenantEnv environment) {
}
