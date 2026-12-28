package com.inulivion.nequoia.groom.response;

import com.inulivion.nequoia.knead.entity.User;
import com.inulivion.nequoia.knead.enums.UserConnection;

import java.util.UUID;

public record UserResponse(UUID id, String email, UserConnection connection) {

    public static UserResponse from(User user) {
        return new UserResponse(user.getId(), user.getEmail(), user.getConnection());
    }
}
