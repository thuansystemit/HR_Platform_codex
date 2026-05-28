package com.hrportal.iam.repository;

import com.hrportal.iam.entity.UserRole;
import com.hrportal.iam.entity.UserRoleId;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRoleRepository extends JpaRepository<UserRole, UserRoleId> {

    List<UserRole> findByUserId(UUID userId);
}
