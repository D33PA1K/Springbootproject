package com.deepak.springboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deepak.springboot.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long>{

}
