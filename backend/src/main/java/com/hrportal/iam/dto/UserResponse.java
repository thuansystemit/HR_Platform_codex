package com.hrportal.iam.dto;

import com.hrportal.iam.entity.UserStatus;
import java.util.UUID;

public record UserResponse(
        UUID id,
        String username,
        String email,
        String displayName,
        UserStatus status
) {
}
