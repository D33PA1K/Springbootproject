package com.deepak.springboot.ServiceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deepak.springboot.Repository.UserRepository;
import com.deepak.springboot.Service.UserService;
import com.deepak.springboot.entity.User;

@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	private UserRepository userRepository;
	@Override
	public User CreateUser(User user) {
		
		return userRepository.save(user);
	}
	@Override
	public List<User> getAllUsersDetails() {
		return userRepository.findAll();
	}
	@Override
	public Optional<User> getUserbyId(int id) {
		return userRepository.findById(id);
	}
	@Override
	public User updateUserDetails(int id, User user) {
		User newuser = userRepository.findById(id).orElse(null);
		if(newuser!=null) {
			return userRepository.save(user);
		}
		else {
			throw new RuntimeException("User not found with id:"+id);
		}
		
	}
	@Override
	public void DeleteUser(int id) {
		// TODO Auto-generated method stub
		 userRepository.deleteById(id);

	}


	
	

}
