package com.banking.system.audit;

import com.banking.system.service.AuditService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AuditLogger {

    @Autowired
    private AuditService auditService;

    public void log(String username,
                    String action,
                    String status,
                    String description) {

        auditService.saveAuditLog(
                username,
                action,
                status,
                description
        );
    }
}