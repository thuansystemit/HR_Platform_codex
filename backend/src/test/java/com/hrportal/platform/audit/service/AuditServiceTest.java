package com.hrportal.platform.audit.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.hrportal.platform.audit.entity.AuditEvent;
import com.hrportal.platform.audit.repository.AuditEventRepository;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
class AuditServiceTest {

    @Autowired
    private AuditService auditService;

    @Autowired
    private AuditEventRepository auditEventRepository;

    @Test
    void recordsAuditEvent() {
        AuditEvent event = auditService.record(
                UUID.fromString("30000000-0000-0000-0000-000000000002"),
                "IAM_PERMISSION_VIEW",
                "USER",
                "30000000-0000-0000-0000-000000000003",
                "127.0.0.1",
                "test"
        );

        assertThat(event.getId()).isNotNull();
        assertThat(auditEventRepository.findById(event.getId())).isPresent();
    }
}
