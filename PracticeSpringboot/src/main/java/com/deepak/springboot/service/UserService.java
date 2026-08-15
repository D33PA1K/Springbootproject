package com.deepak.springboot.service;

import java.util.List;

import com.deepak.springboot.dto.UserDto;

public interface UserService {
	
	UserDto adduser(UserDto userdto);
	List<UserDto> getAll();
	UserDto getById(Integer id);
	UserDto updateaddress(Integer id, String address);
	void deleteuser(Integer id);
	
}
