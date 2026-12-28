package com.inulivion.nequoia.groom.controller;

import com.inulivion.nequoia.groom.response.UserResponse;
import com.inulivion.nequoia.knead.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/workspaces/{workspaceId}/tenants/{tenantId}/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    public List<UserResponse> getUsers(@PathVariable String workspaceId, @PathVariable String tenantId) {
        return userService.findByTenant(workspaceId, tenantId).stream().map(UserResponse::from).toList();
    }
}
