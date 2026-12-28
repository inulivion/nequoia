package com.inulivion.nequoia.knead.entity;

import com.inulivion.nequoia.scritch.entity.AbstractBaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "application_secrets")
public class ApplicationSecret extends AbstractBaseEntity {

    @Id
    @Column(name = "client_id")
    private String clientId;

    @MapsId
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "client_id")
    private Application application;

    @Column(name = "client_secret_hash")
    private String clientSecretHash;
}
