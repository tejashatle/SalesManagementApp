package com.example.project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.project.entity.User;
import com.example.project.service.UserService;

@RestController
@RequestMapping("/user")
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@GetMapping("/users")
	public List<User> getUser(){
		
		List<User> user = userService.getUsers();
		
		return user;
	}
	
	
	@PutMapping
	public ResponseEntity<User> updateUser(@RequestBody User user){
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String userName = authentication.getName();
		
		User updateUser = userService.updateUser(userName, user);
		
		if(updateUser != null) {
			return new ResponseEntity<User>(updateUser, HttpStatus.OK);
		}
		
		return new ResponseEntity("User updation failed...", HttpStatus.NOT_FOUND);
	}
	
	@DeleteMapping
	public String deleteUser(){
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String userName = authentication.getName();
		
		String result = userService.deleteUser(userName);
		if(result != null) {
			return result;
		}
		return null;
	}
	
	@PatchMapping
	public String resetPassword(@RequestBody User user) {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String userName = authentication.getName();
		
		String result = userService.resetPassword(userName, user.getPassword());
		if(null != result) {
			return result;
		}
		return "User password reset failed";
	}
	
	@GetMapping("/{userName}/{userPassword}")
	public ResponseEntity<User>  validateUser(@PathVariable("userName") String userName, @PathVariable("userPassword") String userPassword) {
		User user = userService.validateUser(userName, userPassword);
		
		if(user != null) {
			return new ResponseEntity<User>(user, HttpStatus.OK);
		}
		return new ResponseEntity("User validation failed...", HttpStatus.NOT_FOUND);
	}
}
