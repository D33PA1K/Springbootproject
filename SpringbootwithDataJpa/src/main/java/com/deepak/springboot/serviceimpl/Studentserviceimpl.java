package com.deepak.springboot.serviceimpl;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deepak.springboot.Service.StudentService;
import com.deepak.springboot.entity.Student;
import com.deepak.springboot.repository.StudentRepository;

@Service
public class Studentserviceimpl implements StudentService {
	
	@Autowired
	private StudentRepository studentRepository;
	@Override
	public boolean addStudent(Student std) {

		boolean status = false;
		try {
			studentRepository.save(std);
			status = true;
		} catch (Exception e) {
			e.printStackTrace();
			status = false;
		}
		return status;
	}
	
	@Override
	public List<Student> getallStudents() {

		return studentRepository.findAll();
	}

	@Override
	public Student findStudentbyid(long id) {
		// TODO Auto-generated method stub
	   Optional<Student>optional=studentRepository.findById(id);
	   if(optional.isPresent()) {
		   return optional.get();
	   }
	   else {
		return null;
	   }
	}

	@Override
	public boolean updatedetails(long id, float marks) {
		
		Student std = findStudentbyid(id);
		if(std !=null) {
			std.setMarks(marks);
			studentRepository.save(std);
			
			return true;
		}
		return false;
	}

	@Override
	public boolean deleteUser(long id) {
		boolean status = false;
		try {
			studentRepository.deleteById(id);
			status = true;
		} catch (Exception e) {
			status = false;
			e.printStackTrace();
		}
		return status;
	}


}
