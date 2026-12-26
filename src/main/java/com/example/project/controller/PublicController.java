package com.example.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.project.entity.User;
import com.example.project.service.UserService;

@RestController
@RequestMapping("/public")
public class PublicController {

	@Autowired
	private UserService userService;
	
	public String healthCheck() {
		return "Ok";
	}
	
	@PostMapping("/addUser")
	public ResponseEntity<User> addUser(@RequestBody User user){
		
		User savedUser = userService.addNewUser(user);
		
		if(savedUser != null) {
			return new ResponseEntity<User>(savedUser, HttpStatus.OK);
		}
		
		return new ResponseEntity("User with same username exist.", HttpStatus.NOT_FOUND);
	}
}
