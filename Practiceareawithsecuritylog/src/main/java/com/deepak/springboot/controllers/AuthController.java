package com.deepak.springboot.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
 
import com.deepak.springboot.dto.AuthLogin;
import com.deepak.springboot.dto.ResponseMsg;
import com.deepak.springboot.service.UserService;
import com.deepak.springboot.serviceimpl.UserServiceImplementation;
 
@RestController
@RequestMapping("/auth")
public class AuthController {
	@Autowired
	UserServiceImplementation userService;
	@PostMapping("/login")
	public ResponseEntity<?> userLogin(@RequestBody AuthLogin authLogin){
		try { 
			String token = userService.checkLogin(authLogin);
//			userService.checkLogin(authLogin);
			return  ResponseEntity.ok(new ResponseMsg("Login Success",token));
		}
		catch(Exception e) {
			return ResponseEntity.badRequest().body(new ResponseMsg(e.getMessage()));
		}
	}
}
