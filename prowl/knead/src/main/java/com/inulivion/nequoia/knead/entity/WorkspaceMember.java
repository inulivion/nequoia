package com.inulivion.nequoia.knead.entity;

import com.inulivion.nequoia.knead.enums.WorkspaceRole;
import com.inulivion.nequoia.scritch.entity.AbstractBaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "workspace_members")
public class WorkspaceMember extends AbstractBaseEntity {

    @EmbeddedId
    private WorkspaceMemberId id;

    @MapsId("workspaceId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "workspace_id")
    private Workspace workspace;

    @MapsId("memberId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "member_id")
    private Member member;

    @Enumerated(EnumType.STRING)
    @Column(name = "role")
    private WorkspaceRole role;

    @Embeddable
    public record WorkspaceMemberId(

            @Column(name = "workspace_id")
            String workspaceId,

            @Column(name = "member_id")
            UUID memberId) {
    }
}
