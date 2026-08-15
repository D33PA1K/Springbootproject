package com.deepak.springboot.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deepak.springboot.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {
	
}
