package com.employee.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
 
import com.employee.demo.dto.Employeedto;
import com.employee.demo.dto.ResponseMsg;
import com.employee.demo.service.Employeeservice;
 
@RestController
@RequestMapping("/employees")
public class Employeecontroller {
	
	@Autowired
	Employeeservice employeeService;
	@PostMapping("/changes")
public ResponseEntity<Employeedto>	addEmp(@RequestBody Employeedto emDto)
	{
		Employeedto eDto= employeeService.insertEmp(emDto);
		return new ResponseEntity<Employeedto>(eDto,HttpStatus.CREATED);
	}
	@GetMapping("/allemp")
		public ResponseEntity<List<Employeedto>> findAllEmp()
		{
		 List<Employeedto>allEmpDto=	employeeService.getAllEmp();
		 return new ResponseEntity<List<Employeedto>>(allEmpDto,HttpStatus.OK);
		}
		@GetMapping("/emp/{empid}")
		public ResponseEntity<?> findByEmpID(@PathVariable Integer empid){
			try {
		Employeedto eDto=		employeeService.getByEmpId(empid);
		return new ResponseEntity<Employeedto>(eDto,HttpStatus.OK);
			}catch(Exception e)
			{
				return  ResponseEntity.badRequest().body(new ResponseMsg(e.getMessage()));
			}
		}
	
 
}