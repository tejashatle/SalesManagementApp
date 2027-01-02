package com.example.project.controller;


import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.project.entity.User;
import com.example.project.service.UserDetailServiceImpl;
import com.example.project.service.UserService;
import com.example.project.utils.JwtUtil;

@Slf4j
@RestController
@RequestMapping("/public")
public class PublicController {

	@Autowired
	private UserService userService;
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired
	private UserDetailServiceImpl userDetailService;
	
	@Autowired
	private JwtUtil jwtUtil;
	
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
	
	@PostMapping("/login")
	public ResponseEntity<String> login(@RequestBody User user) {
		try {
			authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUserName(), user.getPassword()));
			UserDetails userDetails = userDetailService.loadUserByUsername(user.getUserName());
			String jwt = jwtUtil.generateToken(userDetails.getUsername());
			return new ResponseEntity<>(jwt, HttpStatus.OK);
		}catch(Exception ex) {
			System.out.println("Exception occured while createAuthenticationToken " + ex);
			return new ResponseEntity<String>("Incortrect username and password", HttpStatus.BAD_REQUEST);
		}
	}
}
