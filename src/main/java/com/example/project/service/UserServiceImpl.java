package com.example.project.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.project.entity.User;
import com.example.project.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	private UserRepository userRepository;

	@Override
	public List<User> getUsers() {
		
		return userRepository.findAll();
	}

	@Override
	public User addUser(User user) {
		
		List<User> usr = userRepository.findByUserName(user.getUserName());
		if(null != usr && !usr.isEmpty()) {
			return null;
		}
		return userRepository.save(user);
	}
	
	public Optional<User> getUserById(int userId) {
		return userRepository.findById(userId);
	}

	@Override
	public User updateUser(int userId, User user) {
		
		User userToUpdate = getUserById(userId).orElse(null);
		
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
	public String deleteUser(int userId) {
		
		User userToDelete = getUserById(userId).orElse(null);
		if(null != userToDelete) {
			userRepository.delete(userToDelete);
			return "User deleted";
		}
		return null;
	}

	@Override
	public String resetPassword(int userId, String userPassword) {
		
		User userToResetPass = getUserById(userId).orElse(null);
		
		if(null != userToResetPass) {
			userToResetPass.setPassword(userPassword);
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
