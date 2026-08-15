package com.deepak.springboot.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CurrentTimestamp;
 
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
 
@Entity
public class AuditLog {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer auditId;
	@ManyToOne
	@JoinColumn(name = "user_id")
	private User user;
	private String action;
	private String module;
	@CurrentTimestamp
	private LocalDateTime timestamp;
	private String ipAddress;
	public AuditLog() {
	}

 
	public String getIpAddress() {
		return ipAddress;
	}
 
 
	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}
 
 
	public AuditLog(Integer auditId, User user, String action, String module, LocalDateTime timestamp,
			String ipAddress) {
		super();
		this.auditId = auditId;
		this.user = user;
		this.action = action;
		this.module = module;
		this.timestamp = timestamp;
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
