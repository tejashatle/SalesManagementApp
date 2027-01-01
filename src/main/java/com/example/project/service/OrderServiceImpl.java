package com.example.project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.project.entity.Customer;
import com.example.project.entity.Orders;
import com.example.project.entity.Product;
import com.example.project.entity.User;
import com.example.project.repository.OrderRepository;
import com.example.project.repository.UserRepository;

@Service
public class OrderServiceImpl implements OrderService{
	
	@Autowired
	private OrderRepository orderRepository;
	
	@Autowired
	private ProductService productService;
	
	@Autowired
	private CustomerService customerService;
	
	@Autowired
	private UserRepository userRepository;

	@Override
	public List<Orders> getOrders(String userName) {
		
		List<User> users = userRepository.findByUserName(userName);
		User user = users.size() > 0 ? users.get(0) : null;
		if(user != null) {
			return orderRepository.findByUser_UserId(user.getUserId());
		}
		return null;
	}
	
	public void setUser(String userName, Orders order) {
		List<User> users = userRepository.findByUserName(userName);
		User user = users.size() > 0 ? users.get(0) : null;
		order.setUser(user);
	}

	@Override
	public Orders addOrder(Orders orders, String userName) {
		//Product product = productService.getProductById(orders.getProduct().getProductId());
		Customer cust = customerService.getCustomerById(orders.getCustomer().getCustomerId());
		setUser(userName, orders);
		orders.setCustomerName(cust.getCustomerName());
		//orders.setProductName(product.getProductName());
		//orders.setCategory(product.getCategory());
		//orders.setTotal(orders.getPrice() * orders.getQuantity());
		Orders order = orderRepository.save(orders);
		return order;
	}
	
	public Orders getOrderById(int orderId) {
		return orderRepository.getById(orderId);
	}


	@Override
	public Orders updateOrder(int orderId, Orders order) {
		
		//Product product = productService.getProductById(order.getProduct().getProductId());
		Customer cust = customerService.getCustomerById(order.getCustomer().getCustomerId());
		
		
		Orders orderToUpdate = getOrderById(orderId);
		
		if(null != orderToUpdate) {
			//orderToUpdate.setProduct(order.getProduct());
			//orderToUpdate.setProductName(product.getProductName());
			//orderToUpdate.setCategory(product.getCategory());
			orderToUpdate.setCustomer(order.getCustomer());
			orderToUpdate.setCustomerName(cust.getCustomerName());
//			orderToUpdate.setPrice(order.getPrice());
//			orderToUpdate.setQuantity(order.getQuantity());
			orderToUpdate.setStatus(order.getStatus());
			//orderToUpdate.setTotal(order.getPrice() * order.getQuantity());
		}
		
		Orders updatedOrder = orderRepository.save(orderToUpdate);
		if(null != updatedOrder) {
			return updatedOrder;
		}
		return null;
	}

	@Override
	public String deleteOrder(int orderId) {
		Orders orderToDelete = getOrderById(orderId);
		if(null != orderToDelete) {
			orderRepository.delete(orderToDelete);
			return "Order deleted";
		}
		return null;
	}

}
