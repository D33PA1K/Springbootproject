package com.logitrack.demo.repository;
 
import org.springframework.data.jpa.repository.JpaRepository;
 
import com.logitrack.demo.entity.AuditLog;
 
public interface AuditLogRepository extends JpaRepository<AuditLog, Integer>{
 
}