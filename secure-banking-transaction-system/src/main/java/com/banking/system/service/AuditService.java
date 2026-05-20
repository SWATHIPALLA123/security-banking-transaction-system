package com.banking.system.service;

import com.banking.system.entity.AuditLog;

import java.util.List;

public interface AuditService {

    void saveAuditLog(
            String username,
            String action,
            String status,
            String description
    );

    List<AuditLog> getAllLogs();
}