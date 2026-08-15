package com.deepak.springboot.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.deepak.springboot.Service.UserService;
import com.deepak.springboot.entity.User;

@RestController
public class MyController {
	
	@Autowired
	private UserService userService;
	@PostMapping("/user")
	public User addUserDetails(@RequestBody User user) {
		return userService.CreateUser(user);
	}
	
	@GetMapping("/users")
	public List<User> AllUsersList(){
		return userService.getAllUsersDetails();
	}
	
	@GetMapping("/user/{id}")
	public ResponseEntity<User> UserIDDetails(@PathVariable int id){
		User user =  userService.getUserbyId(id).orElse(null);
		if(user != null) {
			return ResponseEntity.ok().body(user);
		}
		else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@PutMapping("/user/{id}")
	public ResponseEntity<User> UpdateUser(@PathVariable int id, @RequestBody User user){
		User updtuser = userService.updateUserDetails(id, user);
		if(updtuser !=null) {
			return ResponseEntity.ok(updtuser);
		}
		else {
			return ResponseEntity.notFound().build();
		}
	}
		
	@DeleteMapping("/user/{id}")
	public ResponseEntity<User> deleteUser(@PathVariable int id){
		userService.DeleteUser(id);
		return ResponseEntity.noContent().build();
	}
}
