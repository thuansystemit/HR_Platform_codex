package com.hrportal.iam.repository;

import com.hrportal.iam.entity.RolePermission;
import com.hrportal.iam.entity.RolePermissionId;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RolePermissionRepository extends JpaRepository<RolePermission, RolePermissionId> {

    List<RolePermission> findByRoleIdIn(Collection<UUID> roleIds);
}
