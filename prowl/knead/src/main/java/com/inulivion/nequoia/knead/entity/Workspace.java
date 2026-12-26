package com.inulivion.nequoia.knead.entity;

import com.inulivion.nequoia.scritch.entity.AbstractBaseEntity;
import com.inulivion.nequoia.scritch.util.IdGenerator;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "workspaces")
public class Workspace extends AbstractBaseEntity {

    @Id
    @Column(name = "id")
    private String id;

    @Column(name = "name")
    private String name;

    @OneToMany(mappedBy = "workspace")
    private List<Tenant> tenants;

    @PrePersist
    private void prePersist() {
        if (this.id == null) {
            this.id = IdGenerator.generateShortId(8);
        }
    }
}
