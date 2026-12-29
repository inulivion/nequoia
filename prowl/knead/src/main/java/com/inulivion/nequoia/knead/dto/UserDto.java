package com.inulivion.nequoia.knead.dto;

import com.inulivion.nequoia.knead.entity.User;

import java.util.UUID;

public record UserDto(UUID id, String email) {

    public static UserDto from(User user) {
        return new UserDto(user.getId(), user.getEmail());
    }
}
