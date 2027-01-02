package com.example.project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.project.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Integer>{

	List<Product> findByProductName(String productName);
	
	List<Product> findByUser_UserId(Integer userId);
	
	List<Product> findByProductNameAndUser_UserName(String productName, String userName);
}
