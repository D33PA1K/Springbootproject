package com.employee.demo.serviceimplementation;

import java.util.ArrayList;
import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.employee.demo.EmpprojectrestapiApplication;
import com.employee.demo.dto.Employeedto;
import com.employee.demo.entities.Employee;
import com.employee.demo.repository.Employeerepo;
import com.employee.demo.service.Employeeservice;
 
@Service
public class EmployeeServiceImplementation  implements Employeeservice {
	@Autowired
	Employeerepo emRepo;
	@Override
	public Employeedto insertEmp(Employeedto emDto) {
		Employee e = new Employee();
		e.setName(emDto.getName());
		e.setEmail(emDto.getEmail());
		e.setPassword(emDto.getPassword());
		Employee empRes=emRepo.save(e);
	Employeedto eDto= new Employeedto();
	eDto.setEmpid(empRes.getEmpid());
	eDto.setName(empRes.getName());
	eDto.setEmail(empRes.getEmail());
	eDto.setPassword(empRes.getPassword());
	return eDto;
	}
	@Override
	public List<Employeedto> getAllEmp() {
 
	List<Employee> allEmp=	emRepo.findAll();
	List<Employeedto> allEmpDto= new ArrayList<>();
	for (Employee empRes : allEmp)
	{	
		Employeedto eDto= new Employeedto();
		eDto.setEmpid(empRes.getEmpid());
		eDto.setName(empRes.getName());
		eDto.setEmail(empRes.getEmail());
		eDto.setPassword(empRes.getPassword());
		allEmpDto.add(eDto);
	}
		return allEmpDto;
	}
	@Override
	public Employeedto getByEmpId(Integer empid) throws Exception {
 
 
	Employee empRes=emRepo.findById(empid).orElseThrow(()->new Exception("Emp ID not found: "+empid));
	Employeedto eDto= new Employeedto();
	eDto.setEmpid(empRes.getEmpid());
	eDto.setName(empRes.getName());
	eDto.setEmail(empRes.getEmail());
	eDto.setPassword(empRes.getPassword());
		return eDto;
	}

	public Employeedto deleteEmpId(Integer empid) throws Exception {
		Employee empRes = emRepo.findById(empid).orElseThrow(()->new Exception("Emp Id is not found:"+empid));
		emRepo.delete(empRes);
	}
}
