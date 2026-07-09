package com.example.DevSecOps.repository;

import com.example.DevSecOps.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;


public interface AuditLogRepository 
        extends JpaRepository<AuditLog, Long> {

}