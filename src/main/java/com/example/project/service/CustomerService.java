package com.example.project.service;

import java.util.List;

import com.example.project.entity.Customer;

public interface CustomerService {
	
	public List<Customer> getCustomers();
	
	public Customer addCustomer(Customer customer);
	
	public Customer updateCustomer(int customerId, Customer customer);
	
	public String deleteCustomer(int customerId);
	
	public Customer getCustomerById(int customerId);

}
