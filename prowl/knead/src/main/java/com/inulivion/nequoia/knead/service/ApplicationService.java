package com.inulivion.nequoia.knead.service;

import com.inulivion.nequoia.knead.entity.Application;
import com.inulivion.nequoia.knead.entity.ApplicationSecret;
import com.inulivion.nequoia.knead.repository.ApplicationRepository;
import com.inulivion.nequoia.knead.repository.ApplicationSecretRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ApplicationService {

    private final ApplicationRepository applicationRepository;

    private final ApplicationSecretRepository applicationSecretRepository;

    public Optional<Application> findApplication(String tenantId, String clientId) {
        return applicationRepository.findByClientIdAndTenantId(clientId, tenantId);
    }

    public Optional<ApplicationSecret> findSecret(String clientId) {
        return applicationSecretRepository.findById(clientId);
    }
}
