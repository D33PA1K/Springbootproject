package com.deepak.springboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.deepak.springboot.dto.UserDto;
import com.deepak.springboot.service.UserService;
@RestController
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@PostMapping
	public ResponseEntity<UserDto> createuser(@RequestBody UserDto userDto){
		return ResponseEntity.status(HttpStatus.CREATED).body(userService.adduser(userDto));
	}
	
	@GetMapping
	public ResponseEntity<List<UserDto>> getAllUserDetails(){
		return ResponseEntity.status(HttpStatus.OK).body(userService.getAll());
	}
	
	@GetMapping("/user/{id}")
	public ResponseEntity<UserDto> IdDetails(@PathVariable Integer id){
		return ResponseEntity.ok(userService.getById(id));
	}
	
	@PatchMapping("/user/{id}")
	public ResponseEntity<UserDto> UpdateAddress(@PathVariable Integer id, @RequestParam String email){
		return ResponseEntity.ok(userService.updateaddress(id, email));
	}
	
	@DeleteMapping("/user/{id}")
	public ResponseEntity<Void> DeleteUser(@PathVariable Integer id){
		userService.deleteuser(id);
		return ResponseEntity.noContent().build();
	}
	
//	@DeleteMapping("/user/{id}")
//	public void DeleteUser(@PathVariable Integer id){
//		userService.deleteuser(id);
//	}
	
}
