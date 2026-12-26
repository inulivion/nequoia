package com.inulivion.nequoia.groom.request;

import com.inulivion.nequoia.knead.enums.TenantEnv;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record TenantRequest(

        @NotBlank
        @Size(max = 255)
        String name,

        @NotNull
        TenantEnv environment) {
}
