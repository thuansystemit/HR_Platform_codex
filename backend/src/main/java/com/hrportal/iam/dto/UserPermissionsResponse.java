package com.hrportal.iam.dto;

import java.util.Set;
import java.util.UUID;

public record UserPermissionsResponse(
        UUID userId,
        Set<String> permissions
) {
}
