package com.hrportal.iam.service;

import com.hrportal.iam.dto.PermissionResponse;
import com.hrportal.iam.dto.RoleResponse;
import com.hrportal.iam.dto.UserPermissionsResponse;
import com.hrportal.iam.dto.UserResponse;
import com.hrportal.iam.entity.AppUser;
import com.hrportal.iam.entity.Permission;
import com.hrportal.iam.entity.Role;
import com.hrportal.iam.repository.AppUserRepository;
import com.hrportal.iam.repository.PermissionRepository;
import com.hrportal.iam.repository.RoleRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class IamQueryService {

    private final AppUserRepository appUserRepository;
    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;
    private final PermissionEvaluator permissionEvaluator;

    public IamQueryService(
            AppUserRepository appUserRepository,
            RoleRepository roleRepository,
            PermissionRepository permissionRepository,
            PermissionEvaluator permissionEvaluator
    ) {
        this.appUserRepository = appUserRepository;
        this.roleRepository = roleRepository;
        this.permissionRepository = permissionRepository;
        this.permissionEvaluator = permissionEvaluator;
    }

    @Transactional(readOnly = true)
    public List<UserResponse> listUsers() {
        return appUserRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<RoleResponse> listRoles() {
        return roleRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<PermissionResponse> listPermissions() {
        return permissionRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public UserPermissionsResponse getUserPermissions(UUID userId) {
        return new UserPermissionsResponse(userId, permissionEvaluator.getPermissionCodes(userId));
    }

    private UserResponse toResponse(AppUser user) {
        return new UserResponse(user.getId(), user.getUsername(), user.getEmail(), user.getDisplayName(), user.getStatus());
    }

    private RoleResponse toResponse(Role role) {
        return new RoleResponse(role.getId(), role.getCode(), role.getName(), role.getDescription());
    }

    private PermissionResponse toResponse(Permission permission) {
        return new PermissionResponse(permission.getId(), permission.getCode(), permission.getDescription());
    }
}
