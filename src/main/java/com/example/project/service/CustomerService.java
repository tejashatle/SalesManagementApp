package com.example.project.service;

import java.util.List;

import com.example.project.entity.Customer;
import com.example.project.exception.NoSuchCustomerExistException;

public interface CustomerService {
	
	public List<Customer> getCustomers(String userName);
	
	public Customer addCustomer(Customer customer, String userName);
	
	public Customer updateCustomer(int customerId, String userName, Customer customer) throws NoSuchCustomerExistException;
	
	public String deleteCustomer(int customerId, String userName);
	
	public Customer getCustomerById(int customerId);

}
