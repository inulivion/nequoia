package com.inulivion.nequoia.knead.repository;

import com.inulivion.nequoia.knead.entity.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TenantRepository extends JpaRepository<Tenant, String> {

    List<Tenant> findByWorkspaceIdOrderByCreatedAt(String workspaceId);

    Optional<Tenant> findByIdAndWorkspaceId(String id, String workspaceId);
}
