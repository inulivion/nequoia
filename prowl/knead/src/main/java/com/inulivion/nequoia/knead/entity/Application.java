package com.inulivion.nequoia.knead.entity;

import com.inulivion.nequoia.knead.enums.ApplicationType;
import com.inulivion.nequoia.scritch.entity.AbstractBaseEntity;
import com.inulivion.nequoia.scritch.util.IdGenerator;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "applications")
public class Application extends AbstractBaseEntity {

    @Id
    @Column(name = "client_id")
    private String clientId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tenant_id")
    private Tenant tenant;

    @Column(name = "name")
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "type")
    private ApplicationType type;

    @Column(name = "redirect_uris")
    private List<String> redirectUris;

    @PrePersist
    private void prePersist() {
        if (this.clientId == null) {
            this.clientId = IdGenerator.generateShortId(8);
        }
    }
}
