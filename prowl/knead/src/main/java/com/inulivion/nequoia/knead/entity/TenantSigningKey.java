package com.inulivion.nequoia.knead.entity;

import com.inulivion.nequoia.scritch.entity.AbstractBaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "tenant_signing_keys")
public class TenantSigningKey extends AbstractBaseEntity {

    @Id
    @Column(name = "kid")
    private String kid;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tenant_id")
    private Tenant tenant;

    @Column(name = "private_jwk")
    private String privateJwk;
}
