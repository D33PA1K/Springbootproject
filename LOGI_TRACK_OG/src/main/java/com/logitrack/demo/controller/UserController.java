package com.logitrack.demo.controller;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
 
import com.logitrack.demo.dto.UserDto;
import com.logitrack.demo.service.UserService;
 
@RestController
@RequestMapping("/logitrack")
public class UserController {
	
	@Autowired
	UserService userService;
	
	@PostMapping("/register")
	public ResponseEntity<UserDto> addEmployee(@RequestBody UserDto userDto){
		
		UserDto uDto = userService.addUser(userDto);
		
		return new ResponseEntity<UserDto>(uDto,HttpStatus.CREATED);
	}
	
}

 