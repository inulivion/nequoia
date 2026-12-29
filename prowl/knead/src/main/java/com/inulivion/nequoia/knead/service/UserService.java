package com.inulivion.nequoia.knead.service;

import com.inulivion.nequoia.knead.entity.User;
import com.inulivion.nequoia.knead.entity.UserCredential;
import com.inulivion.nequoia.knead.enums.UserConnection;
import com.inulivion.nequoia.knead.repository.UserCredentialRepository;
import com.inulivion.nequoia.knead.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService {

    private final UserRepository userRepository;

    private final UserCredentialRepository userCredentialRepository;

    private final TenantService tenantService;

    public List<User> findByTenant(String workspaceId, String tenantId) {
        // テナントがワークスペースに属していなければ例外になる
        var tenant = tenantService.findById(workspaceId, tenantId);
        return userRepository.findByTenantIdOrderByCreatedAt(tenant.getId());
    }

    public Optional<User> findById(UUID id) {
        return userRepository.findById(id);
    }

    public Optional<UserCredential> findCredential(String tenantId, String email) {
        return userCredentialRepository.findByUserTenantIdAndUserConnectionAndUserEmail(
                tenantId, UserConnection.USERNAME_PASSWORD_AUTHENTICATION, email);
    }
}
