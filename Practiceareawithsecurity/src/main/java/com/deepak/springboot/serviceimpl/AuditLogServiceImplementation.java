package com.deepak.springboot.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import com.deepak.springboot.dto.AuditLogDto;
import com.deepak.springboot.entity.AuditLog;
import com.deepak.springboot.entity.User;
import com.deepak.springboot.repository.AuditLogRepository;
import com.deepak.springboot.repository.UserRepository;
import com.deepak.springboot.service.AuditLogService;
 
@Service
public class AuditLogServiceImplementation implements AuditLogService{
	@Autowired
	private AuditLogRepository auditRepo;
	@Autowired
	private UserRepository userRepo;
 
	@Override
	public AuditLogDto saveLog(AuditLogDto dto) throws Exception {
		User user = userRepo.findById(dto.getUser().getUserId()).orElseThrow(()->new Exception("User not found"));
		AuditLog log = new AuditLog();
		log.setAction(dto.getAction());
		log.setTimestamp(dto.getTimestamp());
		log.setModule(dto.getModule());
		log.setIpAddress(dto.getIpAddress());
		log.setUser(user);
		auditRepo.save(log);
		return dto;

	}
 
}