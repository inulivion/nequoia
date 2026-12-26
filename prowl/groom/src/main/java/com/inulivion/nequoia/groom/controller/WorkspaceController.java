package com.inulivion.nequoia.groom.controller;

import com.inulivion.nequoia.groom.request.WorkspaceRequest;
import com.inulivion.nequoia.groom.response.WorkspaceResponse;
import com.inulivion.nequoia.knead.service.WorkspaceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/workspaces")
@RequiredArgsConstructor
public class WorkspaceController {

    private final WorkspaceService workspaceService;

    @GetMapping
    public List<WorkspaceResponse> getWorkspaces() {
        return workspaceService.findAll().stream().map(WorkspaceResponse::from).toList();
    }

    @GetMapping("/{id}")
    public WorkspaceResponse getWorkspace(@PathVariable String id) {
        return WorkspaceResponse.from(workspaceService.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createWorkspace(@RequestBody @Validated WorkspaceRequest request) {
        workspaceService.create(request.name());
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void updateWorkspace(@PathVariable String id, @RequestBody @Validated WorkspaceRequest request) {
        workspaceService.update(id, request.name());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteWorkspace(@PathVariable String id) {
        workspaceService.delete(id);
    }
}
