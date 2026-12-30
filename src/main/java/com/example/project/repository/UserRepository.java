package com.example.project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.project.entity.Product;
import com.example.project.entity.User;

public interface UserRepository extends JpaRepository<User, Integer>{
	
	User findByUserNameAndPassword(String username, String password);
	
	List<User> findByUserName(String username);

}
