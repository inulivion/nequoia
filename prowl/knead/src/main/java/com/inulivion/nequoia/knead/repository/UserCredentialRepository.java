package com.inulivion.nequoia.knead.repository;

import com.inulivion.nequoia.knead.entity.UserCredential;
import com.inulivion.nequoia.knead.enums.UserConnection;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserCredentialRepository extends JpaRepository<UserCredential, UUID> {

    Optional<UserCredential> findByUserTenantIdAndUserConnectionAndUserEmail(
            String tenantId, UserConnection connection, String email);
}
