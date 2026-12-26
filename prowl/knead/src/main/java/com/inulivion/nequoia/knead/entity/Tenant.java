package com.inulivion.nequoia.knead.entity;

import com.inulivion.nequoia.knead.enums.TenantEnv;
import com.inulivion.nequoia.scritch.entity.AbstractBaseEntity;
import com.inulivion.nequoia.scritch.util.IdGenerator;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "tenants")
public class Tenant extends AbstractBaseEntity {

    @Id
    @Column(name = "id")
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "workspace_id")
    private Workspace workspace;

    @Enumerated(EnumType.STRING)
    @Column(name = "environment")
    private TenantEnv environment;

    @Column(name = "name")
    private String name;

    @PrePersist
    private void prePersist() {
        if (this.id == null) {
            this.id = IdGenerator.generateShortId(8);
        }
    }
}
