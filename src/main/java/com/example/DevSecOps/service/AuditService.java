package com.example.DevSecOps.service;


import com.example.DevSecOps.entity.AuditLog;
import com.example.DevSecOps.repository.AuditLogRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;


@Service
public class AuditService {


    private final AuditLogRepository auditLogRepository;


    public AuditService(AuditLogRepository auditLogRepository){

        this.auditLogRepository = auditLogRepository;

    }



    public void log(
            String username,
            String action,
            String details
    ){


        AuditLog auditLog = new AuditLog();


        auditLog.setUsername(username);

        auditLog.setAction(action);

        auditLog.setDetails(details);

        auditLog.setTimestamp(
                LocalDateTime.now()
        );


        auditLogRepository.save(auditLog);

    }

}