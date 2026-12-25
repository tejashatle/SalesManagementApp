package com.example.project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.project.entity.Product;
import com.example.project.entity.User;
import com.example.project.repository.ProductRepository;
import com.example.project.repository.UserRepository;

@Service
public class ProductServiceImpl implements ProductService{
	
	@Autowired
	private ProductRepository productRepository;
	
	@Autowired
	private UserRepository userRepository;

	@Override
	public List<Product> getProducts() {
		return productRepository.findAll();
	}

	@Override
	public Product addProduct(Product product) {
		
		User user = userRepository.getById(product.getUser().getUserId());
		product.setUser(user);
		
		List<Product> existingProduct = productRepository.findByProductName(product.getProductName());
		if(null != existingProduct && !existingProduct.isEmpty()) {
			return null;
		}
		return productRepository.save(product);
	}
	

	public Product getUserById(int productId) {
		return productRepository.getById(productId);
	}


	@Override
	public Product updateProduct(int productId, Product product) {
		Product productToUpdate = getUserById(productId);
		
		List<Product> existingProduct = productRepository.findByProductName(product.getProductName());
		if(null != existingProduct && !existingProduct.isEmpty()) {
			return null;
		}
		
		if(null != productToUpdate) {
			productToUpdate.setDescription(product.getDescription());
			productToUpdate.setCategory(product.getCategory());
			productToUpdate.setBuyingPrice(product.getBuyingPrice());
			productToUpdate.setVendorName(product.getVendorName());
		}
		
		Product updatedProduct = productRepository.save(productToUpdate);
		if(null != updatedProduct) {
			return updatedProduct;
		}
		return null;
	}

	@Override
	public String deleteProduct(int productId) {
		Product productToDelete = getUserById(productId);
		if(null != productToDelete) {
			productRepository.delete(productToDelete);
			return "Product deleted...";
		}
		return null;
	}

	@Override
	public Product getProductById(int productId) {
		return productRepository.getById(productId);
	}
	


}
