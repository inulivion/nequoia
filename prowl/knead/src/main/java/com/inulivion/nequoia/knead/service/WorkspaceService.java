package com.inulivion.nequoia.knead.service;

import com.inulivion.nequoia.knead.entity.Workspace;
import com.inulivion.nequoia.knead.repository.WorkspaceRepository;
import com.inulivion.nequoia.scritch.exception.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class WorkspaceService {

    private final WorkspaceRepository workspaceRepository;

    public List<Workspace> findAll() {
        return workspaceRepository.findAll(Sort.by("createdAt"));
    }

    public Workspace findById(String id) {
        return workspaceRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("ワークスペースが見つかりません。"));
    }

    public void create(String name) {
        var workspace = new Workspace();
        workspace.setName(name);
        workspaceRepository.save(workspace);
    }

    public void update(String id, String name) {
        findById(id).setName(name);
    }

    public void delete(String id) {
        workspaceRepository.delete(findById(id));
    }
}
