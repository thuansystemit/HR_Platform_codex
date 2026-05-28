package com.hrportal.iam.service;

import java.util.Set;
import java.util.UUID;

public interface PermissionEvaluator {

    boolean hasPermission(UUID userId, String permissionCode);

    Set<String> getPermissionCodes(UUID userId);
}
