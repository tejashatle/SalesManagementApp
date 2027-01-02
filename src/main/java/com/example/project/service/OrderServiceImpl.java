package com.example.project.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.project.entity.Customer;
import com.example.project.entity.Orders;
import com.example.project.entity.OrdersItem;
import com.example.project.entity.Product;
import com.example.project.entity.User;
import com.example.project.exception.InvalidCustomerUserException;
import com.example.project.exception.InvalidProductUserException;
import com.example.project.exception.NoSuchCustomerExistException;
import com.example.project.exception.NoSuchProductExistException;
import com.example.project.repository.OrderRepository;
import com.example.project.repository.ProductRepository;
import com.example.project.repository.UserRepository;

@Service
public class OrderServiceImpl implements OrderService{
	
	@Autowired
	private OrderRepository orderRepository;
	
	@Autowired
	private ProductService productService;
	
	@Autowired
	private ProductRepository productRepository;
	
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
	
	public Orders setUserOrder(String userName, Orders order) {
		List<User> users = userRepository.findByUserName(userName);
		User user = users.size() > 0 ? users.get(0) : null;
		if(user != null) {
			try {
				order.setUser(user);
			}catch(Exception ex) {
				System.out.println("Caught exception: "+ ex.getMessage());
			}
		}else {
			throw new UsernameNotFoundException("User not found..");
		}
		
		return order;
	}
	
	public Orders setOrdersItem(Orders order, String userName) throws NoSuchProductExistException, InvalidProductUserException {
		List<OrdersItem> orderItemsList = new ArrayList<>();
		BigDecimal subTotal = new BigDecimal("0.00");
		for(OrdersItem items: order.getItems()) {
			OrdersItem ordersItem = new OrdersItem();
			ordersItem.setOrder(order);
			
			// Get product by id
			Optional<Product> product = productRepository.findById(items.getProduct().getProductId());
			if(!product.isEmpty()) {
				if(product.get().getUser().getUserName().equals(userName)) {
					ordersItem.setProduct(product.get());					
				}else {
					throw new InvalidProductUserException("No such product found for logged in user..");
				}
			}else {
				throw new NoSuchProductExistException("No such product exists: " + items.getProduct().getProductId());
			}
			
			ordersItem.setQuantity(items.getQuantity());
			ordersItem.setUnitSellingPrice(items.getUnitSellingPrice());
			ordersItem.setLineTotal(items.getUnitSellingPrice().multiply(BigDecimal.valueOf(items.getQuantity())));
			orderItemsList.add(ordersItem);
			subTotal = subTotal.add(ordersItem.getLineTotal());
		}
		order.setItems(orderItemsList);
		order.setSubTotal(subTotal);
		order.setTotal(subTotal.doubleValue());
		return order;
	}
	
	public Orders updateOrdersItem(Orders orderToUpdate, Orders order, String userName) throws NoSuchProductExistException, InvalidProductUserException {
		List<OrdersItem> orderItemsList = new ArrayList<>();
		BigDecimal subTotal = new BigDecimal("0.00");
		
		if(order.getItems() != null) { // check if any order items are passed or not if not do not clear previous items.
			orderToUpdate.getItems().clear();			
		
			for(OrdersItem items: order.getItems()) {
				OrdersItem ordersItem = new OrdersItem();
				ordersItem.setOrder(order);
				
				// Get product by id
				Optional<Product> product = productRepository.findById(items.getProduct().getProductId());
				if(!product.isEmpty()) {
					if(product.get().getUser().getUserName().equals(userName)) {
						ordersItem.setProduct(product.get());
					}else {
						throw new InvalidProductUserException("Invalid product for user "+ userName);
					}
				}else {
					throw new NoSuchProductExistException("No such product exists: " + items.getProduct().getProductId());
				}
				
				ordersItem.setQuantity(items.getQuantity());
				ordersItem.setUnitSellingPrice(items.getUnitSellingPrice());
				ordersItem.setLineTotal(items.getUnitSellingPrice().multiply(BigDecimal.valueOf(items.getQuantity())));
				orderItemsList.add(ordersItem);
				subTotal = subTotal.add(ordersItem.getLineTotal());
			}
			orderToUpdate.getItems().addAll(orderItemsList);
			orderToUpdate.setSubTotal(subTotal);
			orderToUpdate.setTotal(subTotal.doubleValue());
		}
		orderToUpdate.setOrderDate(new Date());
		return orderToUpdate;
	}
	
	public Orders updateOrder(Orders orderToUpdate, Orders order) {
		// updating customer
		Customer cust = customerService.getCustomerById(order.getCustomer().getCustomerId());
		orderToUpdate.setCustomerName(cust.getCustomerName());
		orderToUpdate.setCustomer(cust);
		
		orderToUpdate.setDiscount(order.getDiscount());
		orderToUpdate.setDiscountPercent(order.getDiscountPercent());
		orderToUpdate.setOrderDate(order.getOrderDate());
		orderToUpdate.setStatus("PLACED");
		
		return orderToUpdate;
	}
	
	public Orders checkCustomerWithUser(String userName , Orders order) throws InvalidCustomerUserException, NoSuchCustomerExistException{
		Customer customer = customerService.getCustomerById(order.getCustomer().getCustomerId());
		if(customer != null) {
			if(!customer.getUser().getUserName().equals(userName)) {
				throw new InvalidCustomerUserException("No such customer exists with for this user...."+ customer.getCustomerName());
			}
		}else {
			throw new NoSuchCustomerExistException("No such customer found"+ customer.getCustomerName());
		}
		order.setCustomerName(customer.getCustomerName());
		order.setCustomer(customer);
		return order;
	}
	@Override
	public Orders addOrder(Orders orders, String userName) throws NoSuchProductExistException, InvalidCustomerUserException, NoSuchCustomerExistException, InvalidProductUserException {
		setUserOrder(userName, orders);
		checkCustomerWithUser(userName, orders);		
		setOrdersItem(orders, userName);
		
		Orders order = orderRepository.save(orders);
		return order;
	}
	
	public Orders getOrderById(int orderId) {
		return orderRepository.getById(orderId);
	}


	@Override
	public Orders updateOrder(int orderId, Orders order, String userName) throws NoSuchProductExistException, InvalidProductUserException {
		Orders orderToUpdate = getOrderById(orderId);
		setUserOrder(userName, orderToUpdate);
		updateOrdersItem(orderToUpdate, order, userName);
		updateOrder(orderToUpdate, order);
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
