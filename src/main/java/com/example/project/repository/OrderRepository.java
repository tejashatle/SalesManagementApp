package com.example.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.project.entity.Orders;

public interface OrderRepository extends JpaRepository<Orders, Integer>{

}
