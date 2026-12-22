package com.example.project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.project.entity.User;

public interface UserRepository extends JpaRepository<User, Integer>{
	
	User findByUserNameAndPassword(String username, String password);
	
	List<User> findByUserName(String username);

}
