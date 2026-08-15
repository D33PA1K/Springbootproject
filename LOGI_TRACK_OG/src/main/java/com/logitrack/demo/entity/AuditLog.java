package com.logitrack.demo.entity;
 
import java.sql.Timestamp;
 
import org.hibernate.annotations.CurrentTimestamp;
 
import com.logitrack.demo.enumeration.EntityType;
 
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
 
@Entity
public class AuditLog {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Integer auditID;
	Integer userID;
	String action;
	EntityType entityType;
	@CurrentTimestamp
	Timestamp timestamp;

 
	public AuditLog() {
		super();
	}
 
 
	public AuditLog(Integer auditID, Integer userID, String action, EntityType entityType, Timestamp timestamp) {
		super();
		this.auditID = auditID;
		this.userID = userID;
		this.action = action;
		this.entityType = entityType;
		this.timestamp = timestamp;
	}
 
 
	public Integer getAuditID() {
		return auditID;
	}
 
 
	public void setAuditID(Integer auditID) {
		this.auditID = auditID;
	}
 
 
	public Integer getUserID() {
		return userID;
	}
 
 
	public void setUserID(Integer userID) {
		this.userID = userID;
	}
 
 
	public String getAction() {
		return action;
	}
 
 
	public void setAction(String action) {
		this.action = action;
	}
 
 
	public EntityType getEntityType() {
		return entityType;
	}
 
 
	public void setEntityType(EntityType entityType) {
		this.entityType = entityType;
	}
 
 
	public Timestamp getTimestamp() {
		return timestamp;
	}
 
 
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}


}