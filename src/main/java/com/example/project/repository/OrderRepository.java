package com.example.project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.project.entity.Order;
import com.example.project.entity.Orders;

public interface OrderRepository extends JpaRepository<Orders, Integer>{

	List<Orders> findByUser_UserId(Integer userId);

}
