package com.deepak.springboot.service;

import java.util.List;

import com.deepak.springboot.dto.AuthLogin;
import com.deepak.springboot.dto.UserDto;
 
public interface UserService {
	UserDto insertUser(UserDto Udto);
	String checkLogin(AuthLogin authLogin) throws Exception;
	List<UserDto> getAllUsers();
	UserDto getUserById(Integer userId) throws Exception;
	UserDto updateUser(Integer id, UserDto Udto);
	void deleteUser(Integer id) throws Exception;
}
