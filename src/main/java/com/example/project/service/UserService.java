package com.example.project.service;

import java.util.List;
import java.util.Optional;

import com.example.project.entity.Product;
import com.example.project.entity.User;

public interface UserService {
	
	public List<User> getUsers();
	
	public List<Product> getAllProductsByUserName(String username);
	
	public User addUser(User user);
	
	public User addNewUser(User user);

	public User updateUser(String userName, User user);
	
	public String deleteUser(String userName);
	
	public Optional<User> getUserById(int userId);
	
	public String resetPassword(String userName, String userPassword);
	
	public User validateUser(String username, String password);

}
