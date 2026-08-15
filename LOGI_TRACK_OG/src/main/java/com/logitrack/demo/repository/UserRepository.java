package com.logitrack.demo.repository;
 
import org.springframework.data.jpa.repository.JpaRepository;
 
import com.logitrack.demo.entity.User;
 
public interface UserRepository extends JpaRepository<User, Integer>{
 
}