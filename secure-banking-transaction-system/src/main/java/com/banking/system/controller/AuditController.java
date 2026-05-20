package com.banking.system.controller;

import com.banking.system.entity.AuditLog;
import com.banking.system.service.AuditService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/audit")
public class AuditController {

    @Autowired
    private AuditService auditService;

    @GetMapping
    public List<AuditLog> getAllLogs() {

        return auditService.getAllLogs();
    }
}