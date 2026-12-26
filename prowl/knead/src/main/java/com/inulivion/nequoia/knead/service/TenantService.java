package com.inulivion.nequoia.knead.service;

import com.inulivion.nequoia.knead.entity.Tenant;
import com.inulivion.nequoia.knead.enums.TenantEnv;
import com.inulivion.nequoia.knead.repository.TenantRepository;
import com.inulivion.nequoia.scritch.exception.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class TenantService {

    private final TenantRepository tenantRepository;

    private final WorkspaceService workspaceService;

    public List<Tenant> findByWorkspaceId(String workspaceId) {
        return tenantRepository.findByWorkspaceIdOrderByCreatedAt(workspaceId);
    }

    public Tenant findById(String workspaceId, String id) {
        return tenantRepository.findByIdAndWorkspaceId(id, workspaceId)
                .orElseThrow(() -> new EntityNotFoundException("テナントが見つかりません。"));
    }

    public void create(String workspaceId, String name, TenantEnv environment) {
        var tenant = new Tenant();
        tenant.setWorkspace(workspaceService.findById(workspaceId));
        tenant.setName(name);
        tenant.setEnvironment(environment);
        tenantRepository.save(tenant);
    }

    public void update(String workspaceId, String id, String name, TenantEnv environment) {
        var tenant = findById(workspaceId, id);
        tenant.setName(name);
        tenant.setEnvironment(environment);
    }

    public void delete(String workspaceId, String id) {
        tenantRepository.delete(findById(workspaceId, id));
    }
}
