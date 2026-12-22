package com.example.project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.project.entity.Customer;
import com.example.project.service.CustomerService;

@RestController
@RequestMapping("/customer")
public class CustomerController {
	
	@Autowired
	private CustomerService customerService;
	
	@GetMapping("/customers")
	public List<Customer> getCustomer(){
		
		List<Customer> customer = customerService.getCustomers();
		
		return customer;
	}
	
	
	@PostMapping("/addCustomer")
	public ResponseEntity<Customer> addCustomer(@RequestBody Customer customer){
		Customer savedCustomer = customerService.addCustomer(customer);
		
		if(savedCustomer != null) {
			return new ResponseEntity<Customer>(savedCustomer, HttpStatus.OK);
		}
		
		return new ResponseEntity("Order with same exist.", HttpStatus.NOT_FOUND);
	}
	
	@PutMapping("/{customerId}")
	public ResponseEntity<Customer> updateCustomer(@PathVariable("customerId") int customerId, @RequestBody Customer customer){
		
		Customer customerToBeUpdated = customerService.updateCustomer(customerId, customer);
		
		if(customerToBeUpdated != null) {
			return new ResponseEntity<Customer>(customerToBeUpdated, HttpStatus.OK);
		}
		
		return new ResponseEntity("Customer updation failed...as customer name already exist", HttpStatus.NOT_FOUND);
	}
	
	@DeleteMapping("/{customerId}")
	public String deleteCustomer(@PathVariable("customerId") int customerId){
		
		String result = customerService.deleteCustomer(customerId);
		if(result != null) {
			return result;
		}
		return null;
	}
}
