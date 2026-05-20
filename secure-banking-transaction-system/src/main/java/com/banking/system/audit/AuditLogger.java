package com.banking.system.audit;

import org.springframework.stereotype.Component;

@Component
public class AuditLogger {

    public void log(String message) {
        System.out.println("AUDIT : " + message);
    }

}