package com.example.project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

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
	
	
	@PostMapping("/addUser")
	public ResponseEntity<User> addUser(@RequestBody User user){
		
		User savedUser = userService.addUser(user);
		
		if(savedUser != null) {
			return new ResponseEntity<User>(savedUser, HttpStatus.OK);
		}
		
		return new ResponseEntity("User with same username exist.", HttpStatus.NOT_FOUND);
	}
	
	@PutMapping("/{userId}")
	public ResponseEntity<User> updateUser(@PathVariable("userId") int userId, @RequestBody User user){
		
		User updateUser = userService.updateUser(userId, user);
		
		if(updateUser != null) {
			return new ResponseEntity<User>(updateUser, HttpStatus.OK);
		}
		
		return new ResponseEntity("User updation failed...", HttpStatus.NOT_FOUND);
	}
	
	@DeleteMapping("/{userId}")
	public String deleteUser(@PathVariable("userId") int userId){
		
		String result = userService.deleteUser(userId);
		if(result != null) {
			return result;
		}
		return null;
	}
	
	@PatchMapping("/{userId}/{userPassword}")
	public String resetPassword(@PathVariable("userId") int userId, @PathVariable("userPassword") String userPassword) {
		
		String result = userService.resetPassword(userId, userPassword);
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
