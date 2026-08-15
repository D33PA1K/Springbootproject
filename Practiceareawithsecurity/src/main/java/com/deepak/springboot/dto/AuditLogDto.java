package com.deepak.springboot.dto;

import java.time.LocalDateTime;

import com.deepak.springboot.entity.User;
 
public class AuditLogDto {
 
	private Integer auditId;
	private User user;
	private String ipAddress;
	private String action;
	private String module;
	private LocalDateTime timestamp;

	public String getIpAddress() {
		return ipAddress;
	}
 
	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}
 
	public Integer getAuditId() {
		return auditId;
	}
 
	public void setAuditId(Integer auditId) {
		this.auditId = auditId;
	}
 
	public User getUser() {
		return user;
	}
 
	public void setUser(User user) {
		this.user = user;
	}
 
	public String getAction() {
		return action;
	}
 
	public void setAction(String action) {
		this.action = action;
	}
 
	public String getModule() {
		return module;
	}
 
	public void setModule(String module) {
		this.module = module;
	}
 
	public LocalDateTime getTimestamp() {
		return timestamp;
	}
 
	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}


 
}