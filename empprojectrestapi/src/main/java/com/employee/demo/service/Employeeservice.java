package com.employee.demo.service;

import java.util.List;

import com.employee.demo.dto.Employeedto;

public interface Employeeservice {
	Employeedto insertEmp(Employeedto empdto);
	List<Employeedto> getAllEmp();
		Employeedto getByEmpId(Integer empid) throws Exception;
	
}
