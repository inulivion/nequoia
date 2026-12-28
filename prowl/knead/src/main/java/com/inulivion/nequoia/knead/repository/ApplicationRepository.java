package com.inulivion.nequoia.knead.repository;

import com.inulivion.nequoia.knead.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ApplicationRepository extends JpaRepository<Application, String> {

    Optional<Application> findByClientIdAndTenantId(String clientId, String tenantId);
}
