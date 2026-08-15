package com.logitrack.demo.entity;
 
import org.springframework.beans.factory.annotation.Autowired;
 
import com.logitrack.demo.enumeration.Role;
import com.logitrack.demo.enumeration.Status;
 
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn; 
import jakarta.persistence.OneToOne;
 
@Entity
public class User{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Integer userID;
	
	String name;
	
	@Enumerated(EnumType.STRING)
	Role role; //(Shipper/Coordinator/WarehouseOps/Driver/Compliance/Analyst/Admin)
	
	String email;
	Long phone;
	Integer hubID;
	
	@Enumerated(EnumType.STRING)
	Status status; //(Active/Inactive)
	
//	@OneToOne
//	@JoinColumn(name="userID")
//	AuditLog auditLog;
	
 
	public User() {
		super();
	}
	
	public User(Integer userID, String name, Role role, String email, Long phone, Integer hubID, Status status) {
		super();
		this.userID = userID;
		this.name = name;
		this.role = role;
		this.email = email;
		this.phone = phone;
		this.hubID = hubID;
		this.status = status;
	}
 
	public Integer getUserID() {
		return userID;
	}
 
	public void setUserID(Integer userID) {
		this.userID = userID;
	}
 
	public String getName() {
		return name;
	}
 
	public void setName(String name) {
		this.name = name;
	}
 
	public Role getRole() {
		return role;
	}
 
	public void setRole(Role role) {
		this.role = role;
	}
 
	public String getEmail() {
		return email;
	}
 
	public void setEmail(String email) {
		this.email = email;
	}
 
	public Long getPhone() {
		return phone;
	}
 
	public void setPhone(Long phone) {
		this.phone = phone;
	}
 
	public Integer getHubID() {
		return hubID;
	}
 
	public void setHubID(Integer hubID) {
		this.hubID = hubID;
	}
 
	public Status getStatus() {
		return status;
	}
 
	public void setStatus(Status status) {
		this.status = status;
	}
	
 
}