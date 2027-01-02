package com.example.project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.project.entity.Orders;
import com.example.project.entity.User;
import com.example.project.exception.InvalidCustomerUserException;
import com.example.project.exception.InvalidProductUserException;
import com.example.project.exception.NoSuchCustomerExistException;
import com.example.project.exception.NoSuchProductExistException;
import com.example.project.repository.UserRepository;
import com.example.project.service.OrderService;

@RestController
@RequestMapping("/order")
public class OrderController {

	@Autowired
	private OrderService orderService;
	
	@Autowired
	private UserRepository userRepository;
	
	@GetMapping
	public ResponseEntity<List<Orders>> getOrder(){
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String userName = authentication.getName();
		
		List<Orders> orders = orderService.getOrders(userName);
		if(orders == null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(orders);
	}
	
	@PostMapping
	public ResponseEntity<Orders> addOrder(@RequestBody Orders order) throws NoSuchProductExistException, InvalidCustomerUserException, NoSuchCustomerExistException, InvalidProductUserException{
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String userName = authentication.getName();
		
		Orders savedOrders = orderService.addOrder(order, userName);
		
		if(savedOrders != null) {
			return new ResponseEntity<Orders>(savedOrders, HttpStatus.OK);
		}
		
		return new ResponseEntity("Order with same exist.", HttpStatus.NOT_FOUND);
	}
	
	@PutMapping("/{orderId}")
	public ResponseEntity<Orders> updateOrders(@PathVariable("orderId") int orderId, @RequestBody Orders orders) throws NoSuchProductExistException, InvalidProductUserException{
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String userName = authentication.getName();
		
		Orders orderToBeUpdated = orderService.updateOrder(orderId, orders, userName);
		
		if(orderToBeUpdated != null) {
			return new ResponseEntity<Orders>(orderToBeUpdated, HttpStatus.OK);
		}
		
		return new ResponseEntity("Product updation failed...as product name already exist", HttpStatus.NOT_FOUND);
	}
	
	@DeleteMapping("/{orderId}")
	public String deleteOrder(@PathVariable("orderId") int orderId){
		
		String result = orderService.deleteOrder(orderId);
		if(result != null) {
			return result;
		}
		return null;
	}
}
