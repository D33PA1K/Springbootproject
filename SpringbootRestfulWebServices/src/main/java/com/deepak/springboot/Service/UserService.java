package com.deepak.springboot.Service;

import java.util.List;
import java.util.Optional;

import com.deepak.springboot.entity.User;

public interface UserService {
	public User CreateUser(User user);
	public List<User> getAllUsersDetails();
	public Optional<User> getUserbyId(int id);
	public User updateUserDetails(int id,User user);
	public void DeleteUser(int id);
}
