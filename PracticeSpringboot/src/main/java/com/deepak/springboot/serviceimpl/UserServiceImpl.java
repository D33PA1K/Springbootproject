package com.deepak.springboot.serviceimpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deepak.springboot.dto.UserDto;
import com.deepak.springboot.entity.User;
import com.deepak.springboot.repository.UserRepository;
import com.deepak.springboot.service.UserService;

@Service
public class UserServiceImpl implements UserService {
	@Autowired
	private UserRepository userRepository;

	@Override
	public UserDto adduser(UserDto userdto) {
		User user = User.builder()
					.name(userdto.getName())
					.address(userdto.getAddress())
					.email(userdto.getEmail())
					.build();
		User saved = userRepository.save(user);
		return todo(saved);
	}
	
	
	private UserDto todo(User user) {
		return UserDto.builder()
				   .id(user.getId())
				   .name(user.getName())
				   .address(user.getAddress())
				   .email(user.getEmail())
				   .build();
	}


	@Override
	public List<UserDto> getAll() {
		// TODO Auto-generated method stub
		return userRepository.findAll().stream().map(this::todo).collect(Collectors.toList());
	}


	@Override
	public UserDto getById(Integer id) {
		// TODO Auto-generated method stub
		
		return todo(FindEntity(id));
	}
	private User FindEntity(Integer id) {
		return userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
	}


	@Override
	public UserDto updateaddress(Integer id, String address) {
		User user = FindEntity(id);
		user.setAddress(address);
		return todo(userRepository.save(user));
	}


	@Override
	public void deleteuser(Integer id) {
		// TODO Auto-generated method stub
		User user = FindEntity(id);
		userRepository.delete(user);
		
	}
	
}
