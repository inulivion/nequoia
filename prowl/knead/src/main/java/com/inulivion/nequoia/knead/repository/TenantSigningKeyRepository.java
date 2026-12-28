package com.inulivion.nequoia.knead.repository;

import com.inulivion.nequoia.knead.entity.TenantSigningKey;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TenantSigningKeyRepository extends JpaRepository<TenantSigningKey, String> {

    Optional<TenantSigningKey> findByTenantId(String tenantId);
}
