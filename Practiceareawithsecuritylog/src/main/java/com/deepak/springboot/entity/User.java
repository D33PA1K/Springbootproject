package com.deepak.springboot.entity;


import com.deepak.springboot.enumeration.Role;
import com.deepak.springboot.enumeration.Status;
 
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
 
@Entity
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer userId;
	private String name;
	@Enumerated(EnumType.STRING)
	private Role role;
	private String email;
	private String phone;
	private String branchId;
	@Enumerated(EnumType.STRING)
	private Status status;
	private String password;

	public User() {
	}
	public String getPassword() {
		return password;
	}
 
 
	public void setPassword(String password) {
		this.password = password;
	}
 
	public User(Integer userId, String name, Role role, String email, String phone, String branchId, Status status,
			String password) {
		super();
		this.userId = userId;
		this.name = name;
		this.role = role;
		this.email = email;
		this.phone = phone;
		this.branchId = branchId;
		this.status = status;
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