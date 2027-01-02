package com.example.project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.project.entity.Product;
import com.example.project.entity.User;
import com.example.project.exception.InvalidProductUserException;
import com.example.project.exception.NoSuchProductExistException;
import com.example.project.repository.ProductRepository;
import com.example.project.repository.UserRepository;

@Service
public class ProductServiceImpl implements ProductService{
	
	@Autowired
	private ProductRepository productRepository;
	
	@Autowired
	private UserRepository userRepository;
	
	public Product setProductUser(String username, Product product) {
		List<User> users = userRepository.findByUserName(username);
		User user = users.size() > 0 ? users.get(0) : null;
		product.setUser(user);
		return product;
	}

	@Override
	public List<Product> getProducts(String userName) {
		
		List<User> users = userRepository.findByUserName(userName);
		User user = users.size() > 0 ? users.get(0) : null;
		if(user != null) {
			return productRepository.findByUser_UserId(user.getUserId());			
		}
		
		return null;
	}

	@Override
	public Product addProduct(String userName, Product product) {
		setProductUser(userName, product);
		
		List<Product> existingProduct = productRepository.findByProductNameAndUser_UserName(product.getProductName(), userName);
		if(null != existingProduct && !existingProduct.isEmpty()) {
			return null;
		}
		return productRepository.save(product);
	}
	

	public Product getProductById(int productId) {
		return productRepository.findById(productId).orElse(null);
	}

	public boolean checkIfProductWithUser(Product productToUpdate, String username) throws InvalidProductUserException {
		
		User user = productToUpdate.getUser();
		if(user.getUserName() != username) {
			throw new InvalidProductUserException("Product is not associated with username");
		}
		return false;
	}
	
	
	@Override
	public Product updateProduct(int productId, Product product, String username) throws NoSuchProductExistException {
		
		Product productToUpdate = getProductById(productId);
		if (productToUpdate == null) {
			throw new NoSuchProductExistException("Product does not exist");
		}

		try {
			if(productToUpdate.getUser() != null && productToUpdate.getUser().getUserName() != null) {
				checkIfProductWithUser(productToUpdate, username);
			}else {
				throw new NoSuchProductExistException("Product does not exist");
			}
		}catch(InvalidProductUserException ex) {
			System.out.println("Caught exception: "+ ex.getMessage());
		}
		
			productToUpdate.setProductName(product.getProductName());
			productToUpdate.setDescription(product.getDescription());
			productToUpdate.setCategory(product.getCategory());
			productToUpdate.setBuyingPrice(product.getBuyingPrice());
			productToUpdate.setVendorName(product.getVendorName());
			productToUpdate.setSellingPrice(product.getSellingPrice());
			productToUpdate.setQuantity(product.getQuantity());
			setProductUser(username, product);
		
		
		Product updatedProduct = productRepository.save(productToUpdate);
		if(null != updatedProduct) {
			return updatedProduct;
		}
		return null;
	}

	@Override
	public String deleteProduct(int productId, String username) {
		Product productToDelete = getProductById(productId);
		try {
			checkIfProductWithUser(productToDelete, username);
		}catch(InvalidProductUserException ex) {
			System.out.println("Caught exception: "+ ex.getMessage());
		}
		if(null != productToDelete) {
			productRepository.delete(productToDelete);
			return "Product deleted...";
		}
		return null;
	}

	
	


}
