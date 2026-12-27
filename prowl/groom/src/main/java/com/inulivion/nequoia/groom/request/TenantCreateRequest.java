package com.inulivion.nequoia.groom.request;

import com.inulivion.nequoia.knead.enums.TenantEnv;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record TenantCreateRequest(

        // URLに使うため、半角英小文字・数字・ハイフンに限定する（先頭と末尾のハイフンは不可）
        @NotBlank
        @Size(max = 63)
        @Pattern(regexp = "^[a-z0-9]([a-z0-9-]*[a-z0-9])?$")
        String id,

        @NotNull
        TenantEnv environment) {
}
