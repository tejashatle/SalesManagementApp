package com.example.project.service;

import java.util.List;

import com.example.project.entity.Orders;

public interface OrderService {

	public List<Orders> getOrders(String userName);
	
	public Orders addOrder(Orders orders, String userName);
	
	public Orders updateOrder(int orderId, Orders order);
	
	public String deleteOrder(int orderId);

	
}
