package com.example.project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.project.entity.Product;
import com.example.project.exception.NoSuchProductExistException;
import com.example.project.service.ProductService;
import com.example.project.service.UserService;

@RestController
@RequestMapping("/product")
public class ProductController {
	
	@Autowired
	private ProductService productService;
	
	@Autowired
	private UserService userService;

	@GetMapping()
	public ResponseEntity<List<Product>> getProduct(){
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String userName = authentication.getName();

		List<Product> products = productService.getProducts(userName);
		if (products == null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(products);
	}
	
	@PostMapping()
	public ResponseEntity<Product> addProduct(@RequestBody Product product){
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String userName = authentication.getName();
		Product savedProduct = productService.addProduct(userName, product);
		
		if(null != savedProduct) {
			return new ResponseEntity<Product>(savedProduct, HttpStatus.OK);
		}
		
		return new ResponseEntity("Product with same name exist.", HttpStatus.NOT_FOUND);
	}
	
	@PutMapping("/{productId}")
	public ResponseEntity<Product> updateProduct(@PathVariable("productId") int productId, @RequestBody Product product) throws NoSuchProductExistException{
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String userName = authentication.getName();
		Product productToBeUpdated = productService.updateProduct(productId, product, userName);
		
		if(productToBeUpdated != null) {
			return new ResponseEntity<Product>(productToBeUpdated, HttpStatus.OK);
		}
		
		return new ResponseEntity("Product updation failed..", HttpStatus.NOT_FOUND);
	}
	
	@DeleteMapping("/{productId}")
	public String deleteProduct(@PathVariable("productId") int productId){
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String userName = authentication.getName();
		
		String result = productService.deleteProduct(productId, userName);
		if(result != null) {
			return result;
		}
		return null;
	}

}
