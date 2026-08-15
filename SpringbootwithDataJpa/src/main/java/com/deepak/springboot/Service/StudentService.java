package com.deepak.springboot.Service;

import java.util.List;

import com.deepak.springboot.entity.Student;

public interface StudentService {
	public boolean addStudent(Student std);
	public List<Student> getallStudents();
	public Student findStudentbyid(long id);
	public boolean updatedetails(long id,float marks);
	public boolean deleteUser(long id);
}
