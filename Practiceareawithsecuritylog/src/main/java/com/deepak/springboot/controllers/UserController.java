package com.deepak.springboot.controllers;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
 
import com.deepak.springboot.dto.ResponseMsg;
import com.deepak.springboot.dto.UserDto;
import com.deepak.springboot.service.UserService;
 
@RestController
@RequestMapping("/users")
public class UserController {
	
	private static final Logger logger = LoggerFactory.getLogger(UserController.class);
	@Autowired
	UserService userService;
	@PostMapping("/create")
	public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto) {
    
		
		UserDto savedUser = userService.insertUser(userDto);
    return new ResponseEntity<UserDto>(savedUser, HttpStatus.CREATED);
}
	@GetMapping("/alluser")
	public ResponseEntity<List<UserDto>> fetchAll(){
		List<UserDto> alluser = userService.getAllUsers();
		return new ResponseEntity<List<UserDto>>(alluser,HttpStatus.OK);
	}
	@GetMapping("/get/{id}")
	public ResponseEntity<?> getUser(@PathVariable Integer id){
		try {
			UserDto user = userService.getUserById(id);
			return new ResponseEntity<UserDto>(user,HttpStatus.OK);
		}
		catch(Exception e) {
 
			 return new  ResponseEntity<>(new ResponseMsg(e.getMessage()),HttpStatus.BAD_REQUEST);
		}
	}
	@PutMapping("/update/{id}")
	public ResponseEntity<UserDto> updateUser(@PathVariable Integer id,@RequestBody UserDto userDto){
		UserDto updatedUser = userService.updateUser(id, userDto);
		return ResponseEntity.ok(updatedUser);
	}
 
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteUSer(@PathVariable Integer id){
		try {
			userService.deleteUser(id);
			return ResponseEntity.ok("User deleted");
		}
		catch(Exception e) {
			 return new  ResponseEntity<>(new ResponseMsg(e.getMessage()),HttpStatus.NOT_FOUND);
		}
	}
}