package com.example.project.service;

import java.util.List;
import java.util.Optional;

import com.example.project.entity.User;

public interface UserService {
	
	public List<User> getUsers();
	
	public User addUser(User user);
	
	public User updateUser(int userId, User user);
	
	public String deleteUser(int userId);
	
	public Optional<User> getUserById(int userId);
	
	public String resetPassword(int userId, String userPassword);
	
	public User validateUser(String username, String password);

}
