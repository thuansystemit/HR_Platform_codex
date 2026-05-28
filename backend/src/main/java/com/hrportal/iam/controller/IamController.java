package com.hrportal.iam.controller;

import com.hrportal.iam.dto.PermissionResponse;
import com.hrportal.iam.dto.RoleResponse;
import com.hrportal.iam.dto.UserPermissionsResponse;
import com.hrportal.iam.dto.UserResponse;
import com.hrportal.iam.service.IamQueryService;
import java.util.List;
import java.util.UUID;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/iam")
public class IamController {

    private final IamQueryService iamQueryService;

    public IamController(IamQueryService iamQueryService) {
        this.iamQueryService = iamQueryService;
    }

    @GetMapping("/users")
    @PreAuthorize("hasRole('SYSTEM_ADMIN') or hasRole('HR_ADMIN')")
    List<UserResponse> listUsers() {
        return iamQueryService.listUsers();
    }

    @GetMapping("/roles")
    @PreAuthorize("hasRole('SYSTEM_ADMIN') or hasRole('HR_ADMIN')")
    List<RoleResponse> listRoles() {
        return iamQueryService.listRoles();
    }

    @GetMapping("/permissions")
    @PreAuthorize("hasRole('SYSTEM_ADMIN') or hasRole('HR_ADMIN')")
    List<PermissionResponse> listPermissions() {
        return iamQueryService.listPermissions();
    }

    @GetMapping("/users/{userId}/permissions")
    @PreAuthorize("hasRole('SYSTEM_ADMIN') or hasRole('HR_ADMIN')")
    UserPermissionsResponse getUserPermissions(@PathVariable UUID userId) {
        return iamQueryService.getUserPermissions(userId);
    }
}
