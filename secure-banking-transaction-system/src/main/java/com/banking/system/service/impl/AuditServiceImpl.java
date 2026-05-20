package com.banking.system.service.impl;

import com.banking.system.entity.AuditLog;
import com.banking.system.repository.AuditLogRepository;
import com.banking.system.service.AuditService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AuditServiceImpl
        implements AuditService {

    @Autowired
    private AuditLogRepository auditLogRepository;

    @Override
    public void saveAuditLog(
            String username,
            String action,
            String status,
            String description) {

        AuditLog auditLog =
                new AuditLog();

        auditLog.setUsername(username);
        auditLog.setAction(action);
        auditLog.setStatus(status);
        auditLog.setDescription(description);
        auditLog.setTimestamp(
                LocalDateTime.now()
        );

        auditLogRepository.save(auditLog);
    }

    @Override
    public List<AuditLog> getAllLogs() {

        return auditLogRepository.findAll();
    }
}