package com.inulivion.nequoia.groom.response;

import com.inulivion.nequoia.knead.entity.Workspace;

public record WorkspaceResponse(String id, String name) {

    public static WorkspaceResponse from(Workspace workspace) {
        return new WorkspaceResponse(workspace.getId(), workspace.getName());
    }
}
