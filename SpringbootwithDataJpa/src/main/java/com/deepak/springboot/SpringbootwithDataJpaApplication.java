package com.deepak.springboot;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.deepak.springboot.Service.StudentService;
import com.deepak.springboot.entity.Student;
import com.deepak.springboot.serviceimpl.Studentserviceimpl;

@SpringBootApplication
public class SpringbootwithDataJpaApplication {

	public static void main(String[] args) {
	 ApplicationContext context = 	SpringApplication.run(SpringbootwithDataJpaApplication.class, args);
	 StudentService studentservice =  context.getBean(Studentserviceimpl.class);
//	 Student std = new Student();
//	 std.setRollno(13);
//	 std.setName("Tara");
//	 std.setMarks(99.2f);
//	 boolean status = studentservice.addStudent(std);
//	 if(status) {
//		 System.out.println("Insertion successfull");
//	 }
//	 else {
//		 System.out.println("Error occured");
//	 }
	 
//	 List<Student> stdlist = studentservice.getallStudents();
//	 for(Student std : stdlist) {
//		 System.out.println(std.getId());
//		 System.out.println(std.getName());
//		 System.out.println(std.getMarks());
//		 System.out.println("---------------------");
//	 }
//	}
//	 Student std = studentservice.findStudentbyid(1L);
//	 if(std!=null) {
//		 System.out.println(std.getId());
//		 System.out.println(std.getName());
//		 System.out.println(std.getMarks());
//		 System.out.println("---------------------");
//	 }
//	 else {
//		 System.out.println("ID not found");
//	 }
	 
//	 boolean  status = studentservice.updatedetails(1, 88.8f);
//	 if(status) {
//		 System.out.println("Update successfull");
//	 }
//	 else {
//		 System.out.println("Update unsccessfull");
//	 }
	 
	 boolean  status = studentservice.deleteUser(2L);
	 if(status) {
		 System.out.println("Deleted successfull");
	 }
	 else {
		 System.out.println("Deleted unsccessfull");
	 }
}
}
