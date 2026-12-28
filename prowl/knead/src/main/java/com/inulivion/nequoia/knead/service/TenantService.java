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

    public boolean exists(String id) {
        return tenantRepository.existsById(id);
    }

    public void create(String workspaceId, String id, TenantEnv environment) {
        var tenant = new Tenant();
        tenant.setId(id);
        tenant.setWorkspace(workspaceService.findById(workspaceId));
        tenant.setEnvironment(environment);
        tenantRepository.save(tenant);
    }

    public void update(String workspaceId, String id, TenantEnv environment) {
        findById(workspaceId, id).setEnvironment(environment);
    }

    public void delete(String workspaceId, String id) {
        tenantRepository.delete(findById(workspaceId, id));
    }
}
