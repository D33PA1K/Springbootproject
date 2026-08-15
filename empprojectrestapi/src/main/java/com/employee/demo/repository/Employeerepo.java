package com.employee.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
 
import com.employee.demo.entities.Employee;
 
public interface Employeerepo extends JpaRepository<Employee, Integer>{
}