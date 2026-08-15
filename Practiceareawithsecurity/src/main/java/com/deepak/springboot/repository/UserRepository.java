package com.deepak.springboot.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
 
import com.deepak.springboot.entity.User;
 
public interface UserRepository extends JpaRepository<User,Integer>{
	@Query("select u from User u where email=:e and password=:p")
	public Optional<User> validate(String e,String p);
}