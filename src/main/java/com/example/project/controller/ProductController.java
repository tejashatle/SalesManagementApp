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

import com.example.project.entity.Product;
import com.example.project.entity.User;
import com.example.project.service.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {
	
	@Autowired
	private ProductService productService;
	
	@GetMapping("/products")
	public List<Product> getProduct(){
		List<Product> products = productService.getProducts();
		
		return products;
	}
	
	@PostMapping("/addProduct")
	public ResponseEntity<Product> addProduct(@RequestBody Product product){
		
		Product savedProduct = productService.addProduct(product);
		
		if(null != savedProduct) {
			return new ResponseEntity<Product>(savedProduct, HttpStatus.OK);
		}
		
		return new ResponseEntity("Product with same name exist.", HttpStatus.NOT_FOUND);
	}
	
	@PutMapping("/{productId}")
	public ResponseEntity<Product> updateProduct(@PathVariable("productId") int productId, @RequestBody Product product){
		
		Product productToBeUpdated = productService.updateProduct(productId, product);
		
		if(productToBeUpdated != null) {
			return new ResponseEntity<Product>(productToBeUpdated, HttpStatus.OK);
		}
		
		return new ResponseEntity("Product updation failed...as product name already exist", HttpStatus.NOT_FOUND);
	}
	
	@DeleteMapping("/{productId}")
	public String deleteProduct(@PathVariable("productId") int productId){
		
		String result = productService.deleteProduct(productId);
		if(result != null) {
			return result;
		}
		return null;
	}

}
