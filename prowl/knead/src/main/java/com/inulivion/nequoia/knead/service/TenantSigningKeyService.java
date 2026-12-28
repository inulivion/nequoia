package com.inulivion.nequoia.knead.service;

import com.inulivion.nequoia.knead.entity.TenantSigningKey;
import com.inulivion.nequoia.knead.repository.TenantRepository;
import com.inulivion.nequoia.knead.repository.TenantSigningKeyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class TenantSigningKeyService {

    private final TenantSigningKeyRepository tenantSigningKeyRepository;

    private final TenantRepository tenantRepository;

    public Optional<TenantSigningKey> findByTenantId(String tenantId) {
        return tenantSigningKeyRepository.findByTenantId(tenantId);
    }

    public TenantSigningKey create(String tenantId, String kid, String privateJwk) {
        var signingKey = new TenantSigningKey();
        signingKey.setKid(kid);
        signingKey.setTenant(tenantRepository.getReferenceById(tenantId));
        signingKey.setPrivateJwk(privateJwk);
        return tenantSigningKeyRepository.saveAndFlush(signingKey);
    }
}
