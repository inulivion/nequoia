package com.inulivion.nequoia.knead.repository;

import com.inulivion.nequoia.knead.entity.Workspace;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkspaceRepository extends JpaRepository<Workspace, String> {
}
