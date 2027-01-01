package com.example.project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.project.entity.Customer;
import com.example.project.entity.Product;
import com.example.project.entity.User;
import com.example.project.exception.InvalidCustomerUserException;
import com.example.project.exception.InvalidProductUserException;
import com.example.project.exception.NoSuchCustomerExistException;
import com.example.project.exception.NoSuchProductExistException;
import com.example.project.repository.CustomerRepository;
import com.example.project.repository.UserRepository;

@Service
public class CustomerServiceImpl implements CustomerService{
	
	@Autowired
	private CustomerRepository customerRepository;
	
	@Autowired
	private UserRepository userRepository;

	@Override
	public List<Customer> getCustomers(String userName) {
		List<User> users = userRepository.findByUserName(userName);
		User user = users.size() > 0 ? users.get(0) : null;
		if(user != null) {
			return customerRepository.findByUser_UserId(user.getUserId());			
		}
		
		return null;
	}
	
	public void setCustomerUser(String username, Customer customer) {
		List<User> users = userRepository.findByUserName(username);
		User user = users.size() > 0 ? users.get(0) : null;
		customer.setUser(user);
	}

	@Override
	public Customer addCustomer(Customer customer, String userName) {
		setCustomerUser(userName, customer);
		Customer customerAdded = customerRepository.save(customer);
		return customerAdded;
	}
	
	public Customer getCustomerById(int customerId) {
		return customerRepository.findById(customerId).orElse(null);
	}

	public boolean checkIfCustomerWithUser(Customer customerToUpdate, String username) throws InvalidCustomerUserException {
		
		User user = customerToUpdate.getUser();
		if(user.getUserName() != username) {
			throw new InvalidCustomerUserException("Customer is not associated with username");
		}
		return false;
	}

	@Override
	public Customer updateCustomer(int customerId, String userName, Customer customer) throws NoSuchCustomerExistException {
		Customer customerToUpdate = getCustomerById(customerId);
		
		if (customerToUpdate == null) {
			throw new NoSuchCustomerExistException("Customer does not exist");
		}
		
		try {
			if(customerToUpdate.getUser() != null && customerToUpdate.getUser().getUserName() != null) {
				checkIfCustomerWithUser(customerToUpdate, userName);
			}else {
				throw new NoSuchCustomerExistException("Customer does not exist");
			}
		}catch(InvalidCustomerUserException ex) {
			System.out.println("Caught exception: "+ ex.getMessage());
		}
		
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
	public String deleteCustomer(int customerId, String userName) {
		Customer customerToDelete = getCustomerById(customerId);
		
		try {
			checkIfCustomerWithUser(customerToDelete, userName);
		}catch(InvalidCustomerUserException ex) {
			System.out.println("Caught exception: "+ ex.getMessage());
		}
		
		if(null != customerToDelete) {
			customerRepository.delete(customerToDelete);
			return "Customer deleted";
		}
		return null;
	}

}
