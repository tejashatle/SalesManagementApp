package com.example.project.service;

import java.util.List;

import com.example.project.entity.Product;

public interface ProductService {

	public List<Product> getProducts();
	
	public Product addProduct(Product product);
	
	public Product updateProduct(int productId, Product product);
//	
	public String deleteProduct(int productId);
//	
	public Product getProductById(int productId);
//	
//	public String resetPassword(int userId, String userPassword);
//	
//	public String validateUser(String username, String password);
}
