package com.inulivion.nequoia.groom.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record WorkspaceRequest(

        @NotBlank
        @Size(max = 255)
        String name) {
}
