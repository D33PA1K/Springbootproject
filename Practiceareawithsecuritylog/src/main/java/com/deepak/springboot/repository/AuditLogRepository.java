package com.deepak.springboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deepak.springboot.entity.AuditLog;
import com.deepak.springboot.entity.User;
 
public interface AuditLogRepository extends JpaRepository<AuditLog,Integer>{
 
}