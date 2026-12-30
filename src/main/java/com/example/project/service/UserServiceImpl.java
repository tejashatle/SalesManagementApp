package com.example.project.service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.project.entity.Product;
import com.example.project.entity.User;
import com.example.project.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	private UserRepository userRepository;
	
	private static final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

	@Override
	public List<User> getUsers() {
		
		return userRepository.findAll();
	}
	
	@Override
	public List<Product> getAllProductsByUserName(String username) {
		
		List<User> users = userRepository.findByUserName(username);
		if(null != users && !users.isEmpty()) {
			return null;
		}
		return users.get(0).getProducts();
	}

	@Override
	public User addUser(User user) {
		
		List<User> usr = userRepository.findByUserName(user.getUserName());
		if(null != usr && !usr.isEmpty()) {
			return null;
		}
		return userRepository.save(user);
	}
	
	@Override
	public User addNewUser(User user) {
		
		List<User> usr = userRepository.findByUserName(user.getUserName());
		if(null != usr && !usr.isEmpty()) {
			return null;
		}
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		user.setRoles(Arrays.asList("USER"));
		return userRepository.save(user);
	}
	
	public Optional<User> getUserById(int userId) {
		return userRepository.findById(userId);
	}

	@Override
	public User updateUser(String userName, User user) {
		
		List<User> usersList = userRepository.findByUserName(userName);
		User userToUpdate = usersList.size() > 0 ? usersList.get(0) : null;
		
		if(null != userToUpdate) {
			userToUpdate.setUserName(user.getUserName());
			userToUpdate.setFullName(user.getFullName());
			userToUpdate.setEmail(user.getEmail());
		}
		
		User updatedUser = userRepository.save(userToUpdate);
		if(null != updatedUser) {
			return updatedUser;
		}
		return null;
	}

	@Override
	public String deleteUser(String userName) {
		
		List<User> usersList = userRepository.findByUserName(userName);
		User userToDelete = usersList.size() > 0 ? usersList.get(0) : null;
		
		if(null != userToDelete) {
			userRepository.delete(userToDelete);
			return "User deleted";
		}
		return null;
	}

	@Override
	public String resetPassword(String userName, String userPassword) {
		
		List<User> usersList = userRepository.findByUserName(userName);
		User userToResetPass = usersList.size() > 0 ? usersList.get(0) : null;
		
		
		if(null != userToResetPass) {
			userToResetPass.setPassword(passwordEncoder.encode(userPassword));
			userRepository.save(userToResetPass);
			return "User password reseted successfully";
		}
		
		return null;
	}

	@Override
	public User validateUser(String username, String password) {
		
		User user = userRepository.findByUserNameAndPassword(username, password);
		
		if(null != user) {
			return user;
		}
		return null;
	}

}
