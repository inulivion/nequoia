package com.inulivion.nequoia.knead.service;

import com.inulivion.nequoia.knead.entity.UserCredential;
import com.inulivion.nequoia.knead.enums.UserConnection;
import com.inulivion.nequoia.knead.repository.UserCredentialRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService {

    private final UserCredentialRepository userCredentialRepository;

    public Optional<UserCredential> findCredential(String tenantId, String email) {
        return userCredentialRepository.findByUserTenantIdAndUserConnectionAndUserEmail(
                tenantId, UserConnection.USERNAME_PASSWORD_AUTHENTICATION, email);
    }
}
