package com.employee.demo.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "emptbl")
public class Employee {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
		Integer empid;
		String name;
		String email;
		String password;
		public Employee() {  }
		public Integer getEmpid() {
			return empid;
		}
		public void setEmpid(Integer empid) {
			this.empid = empid;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getPassword() {
			return password;
		}
		public void setPassword(String password) {
			this.password = password;
		}
		public Employee(Integer empid, String name, String email, String password) {
			super();
			this.empid = empid;
			this.name = name;
			this.email = email;
			this.password = password;
		}

}
