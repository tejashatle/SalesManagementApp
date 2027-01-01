package com.example.project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.project.entity.Customer;
import com.example.project.entity.Orders;

public interface CustomerRepository extends JpaRepository<Customer, Integer>{
	
	List<Customer> findByUser_UserId(Integer userId);

}
