package com.example.project.service;

import java.util.List;

import com.example.project.entity.Orders;
import com.example.project.exception.InvalidCustomerUserException;
import com.example.project.exception.InvalidProductUserException;
import com.example.project.exception.NoSuchCustomerExistException;
import com.example.project.exception.NoSuchProductExistException;

public interface OrderService {

	public List<Orders> getOrders(String userName);
	
	public Orders addOrder(Orders orders, String userName) throws NoSuchProductExistException, InvalidCustomerUserException, NoSuchCustomerExistException, InvalidProductUserException;
	
	public Orders updateOrder(int orderId, Orders order, String userName) throws NoSuchProductExistException, InvalidProductUserException;
	
	public String deleteOrder(int orderId);

	
}
