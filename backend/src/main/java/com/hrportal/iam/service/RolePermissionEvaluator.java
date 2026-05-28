package com.hrportal.iam.service;

import com.hrportal.iam.entity.Permission;
import com.hrportal.iam.entity.RolePermission;
import com.hrportal.iam.entity.UserRole;
import com.hrportal.iam.repository.PermissionRepository;
import com.hrportal.iam.repository.RolePermissionRepository;
import com.hrportal.iam.repository.UserRoleRepository;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RolePermissionEvaluator implements PermissionEvaluator {

    private final UserRoleRepository userRoleRepository;
    private final RolePermissionRepository rolePermissionRepository;
    private final PermissionRepository permissionRepository;

    public RolePermissionEvaluator(
            UserRoleRepository userRoleRepository,
            RolePermissionRepository rolePermissionRepository,
            PermissionRepository permissionRepository
    ) {
        this.userRoleRepository = userRoleRepository;
        this.rolePermissionRepository = rolePermissionRepository;
        this.permissionRepository = permissionRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public boolean hasPermission(UUID userId, String permissionCode) {
        return getPermissionCodes(userId).contains(permissionCode);
    }

    @Override
    @Transactional(readOnly = true)
    public Set<String> getPermissionCodes(UUID userId) {
        Set<UUID> roleIds = userRoleRepository.findByUserId(userId)
                .stream()
                .map(UserRole::getRoleId)
                .collect(Collectors.toSet());

        if (roleIds.isEmpty()) {
            return Set.of();
        }

        Set<UUID> permissionIds = rolePermissionRepository.findByRoleIdIn(roleIds)
                .stream()
                .map(RolePermission::getPermissionId)
                .collect(Collectors.toSet());

        if (permissionIds.isEmpty()) {
            return Set.of();
        }

        Map<UUID, Permission> permissionsById = permissionRepository.findAllById(permissionIds)
                .stream()
                .collect(Collectors.toMap(Permission::getId, Function.identity()));

        return permissionIds.stream()
                .map(permissionsById::get)
                .filter(permission -> permission != null)
                .map(Permission::getCode)
                .collect(Collectors.toUnmodifiableSet());
    }
}
