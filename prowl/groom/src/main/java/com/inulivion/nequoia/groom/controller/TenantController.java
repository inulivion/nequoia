package com.inulivion.nequoia.groom.controller;

import com.inulivion.nequoia.groom.request.TenantCreateRequest;
import com.inulivion.nequoia.groom.request.TenantUpdateRequest;
import com.inulivion.nequoia.groom.response.TenantResponse;
import com.inulivion.nequoia.knead.service.TenantService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/workspaces/{workspaceId}/tenants")
@RequiredArgsConstructor
public class TenantController {

    private final TenantService tenantService;

    @GetMapping
    public List<TenantResponse> getTenants(@PathVariable String workspaceId) {
        return tenantService.findByWorkspaceId(workspaceId).stream().map(TenantResponse::from).toList();
    }

    @GetMapping("/{id}")
    public TenantResponse getTenant(@PathVariable String workspaceId, @PathVariable String id) {
        return TenantResponse.from(tenantService.findById(workspaceId, id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createTenant(@PathVariable String workspaceId, @RequestBody @Validated TenantCreateRequest request) {
        tenantService.create(workspaceId, request.id(), request.environment());
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void updateTenant(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody @Validated TenantUpdateRequest request) {
        tenantService.update(workspaceId, id, request.environment());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTenant(@PathVariable String workspaceId, @PathVariable String id) {
        tenantService.delete(workspaceId, id);
    }
}
