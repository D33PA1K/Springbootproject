package com.deepak.springboot.dto;

import com.deepak.springboot.enumeration.Role;
import com.deepak.springboot.enumeration.Status;
 
 
public class UserDto {
 
	
	private Integer userId;
	private String name;
	private Role role;
	private String email;
	private String phone;
	private String branchId;
	private Status status;
	private String password;
 
	
	public String getPassword() {
		return password;
	}
 
 
	public void setPassword(String password) {
		this.password = password;
	}
 
 
	public Integer getUserId() {
		return userId;
	}
 
 
	public void setUserId(Integer userId) {
		this.userId = userId;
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
 
 
	public String getPhone() {
		return phone;
	}
 
 
	public void setPhone(String phone) {
		this.phone = phone;
	}
 
 
	public String getBranchId() {
		return branchId;
	}
 
 
	public void setBranchId(String branchId) {
		this.branchId = branchId;
	}
 
 
	public Status getStatus() {
		return status;
	}
 
 
	public void setStatus(Status status) {
		this.status = status;
	}
 
}
