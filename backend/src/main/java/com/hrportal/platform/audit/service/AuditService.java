package com.hrportal.platform.audit.service;

import com.hrportal.platform.audit.entity.AuditEvent;
import com.hrportal.platform.audit.repository.AuditEventRepository;
import java.time.Clock;
import java.time.OffsetDateTime;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuditService {

    private final AuditEventRepository auditEventRepository;
    private final Clock clock;

    public AuditService(AuditEventRepository auditEventRepository, Clock clock) {
        this.auditEventRepository = auditEventRepository;
        this.clock = clock;
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public AuditEvent record(
            UUID actorUserId,
            String action,
            String resourceType,
            String resourceId,
            String ipAddress,
            String userAgent
    ) {
        AuditEvent event = new AuditEvent(
                UUID.randomUUID(),
                actorUserId,
                action,
                resourceType,
                resourceId,
                ipAddress,
                userAgent,
                OffsetDateTime.now(clock)
        );
        return auditEventRepository.save(event);
    }
}
