package com.inulivion.nequoia.knead.repository;

import com.inulivion.nequoia.knead.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    List<User> findByTenantIdOrderByCreatedAt(String tenantId);
}
