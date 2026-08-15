package com.logitrack.demo.dto;
 
import com.logitrack.demo.entity.AuditLog;
import com.logitrack.demo.enumeration.Role;
import com.logitrack.demo.enumeration.Status;
 
public class UserDto {
	Integer userID;
	String name;
	Role role; //(Shipper/Coordinator/WarehouseOps/Driver/Compliance/Analyst/Admin)
	String email;
	Long phone;
	Integer hubID; 
	Status status; //(Active/Inactive)
 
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