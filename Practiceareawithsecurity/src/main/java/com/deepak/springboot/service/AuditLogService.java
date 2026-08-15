package com.deepak.springboot.service;

import com.deepak.springboot.dto.AuditLogDto;

public interface AuditLogService {
	AuditLogDto saveLog(AuditLogDto dto) throws Exception;
}
