package com.example.project.service;

import java.util.List;

import com.example.project.entity.Product;
import com.example.project.entity.User;
import com.example.project.exception.NoSuchProductExistException;

public interface ProductService {

	public List<Product> getProducts(String username);
	
	public Product addProduct(String userName, Product product);
	
	public Product updateProduct(int productId, Product product, String username) throws NoSuchProductExistException;
//	
	public String deleteProduct(int productId, String username);
//	
	public Product getProductById(int productId);
//	
//	public String resetPassword(int userId, String userPassword);
//	
//	public String validateUser(String username, String password);
}
