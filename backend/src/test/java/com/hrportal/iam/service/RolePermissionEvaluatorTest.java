package com.hrportal.iam.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Set;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
class RolePermissionEvaluatorTest {

    private static final UUID HR_ADMIN_USER_ID = UUID.fromString("30000000-0000-0000-0000-000000000002");
    private static final UUID RECRUITER_USER_ID = UUID.fromString("30000000-0000-0000-0000-000000000003");

    @Autowired
    private PermissionEvaluator permissionEvaluator;

    @Test
    void hrAdminHasSensitiveCvPermissions() {
        assertThat(permissionEvaluator.hasPermission(HR_ADMIN_USER_ID, "CV_DOWNLOAD")).isTrue();
        assertThat(permissionEvaluator.hasPermission(HR_ADMIN_USER_ID, "CATEGORY_RBAC_CONFIGURE")).isTrue();
    }

    @Test
    void recruiterHasCvWorkPermissionsButNotDownloadOrRbacConfiguration() {
        Set<String> permissions = permissionEvaluator.getPermissionCodes(RECRUITER_USER_ID);

        assertThat(permissions).contains("CV_UPLOAD", "CV_VIEW_PROFILE", "CV_PARSE");
        assertThat(permissions).doesNotContain("CV_DOWNLOAD", "CATEGORY_RBAC_CONFIGURE");
    }
}
