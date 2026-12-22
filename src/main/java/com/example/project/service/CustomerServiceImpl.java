package com.example.project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.project.entity.Customer;
import com.example.project.repository.CustomerRepository;

@Service
public class CustomerServiceImpl implements CustomerService{
	
	@Autowired
	private CustomerRepository customerRepository;

	@Override
	public List<Customer> getCustomers() {
		return customerRepository.findAll();
	}

	@Override
	public Customer addCustomer(Customer customer) {
		Customer customerAdded = customerRepository.save(customer);
		return customerAdded;
	}
	
	public Customer getCustomerById(int customerId) {
		return customerRepository.getById(customerId);
	}


	@Override
	public Customer updateCustomer(int customerId, Customer customer) {
		Customer customerToUpdate = getCustomerById(customerId);
		
		if(null != customerToUpdate) {
			customerToUpdate.setCustomerName(customer.getCustomerName());
			customerToUpdate.setCustomerAddress(customer.getCustomerAddress());
			customerToUpdate.setMobileNumber(customer.getMobileNumber());
			customerToUpdate.setCustomerEmail(customer.getCustomerEmail());
			customerToUpdate.setCustomerStatus(customer.getCustomerStatus());
		}
		
		Customer updatedCustomer = customerRepository.save(customerToUpdate);
		if(null != updatedCustomer) {
			return updatedCustomer;
		}
		return null;
	}

	@Override
	public String deleteCustomer(int customerId) {
		Customer customerToDelete = getCustomerById(customerId);
		if(null != customerToDelete) {
			customerRepository.delete(customerToDelete);
			return "Customer deleted";
		}
		return null;
	}

}
