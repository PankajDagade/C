package com.user.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.user.model.Product;
import com.user.service.UserFeignClientService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@RestController
@RequestMapping("/order-service")
public class UserController {
	
	
	@Autowired private UserFeignClientService userService;
	
	
	@GetMapping("/product")
	@CircuitBreaker(name = "productFallBack", fallbackMethod = "fallbackAddToProduct")
	public ResponseEntity<List<Product>> getAllProduct()
	{
		List<Product> products = userService.getAllProducts();
		 return new ResponseEntity<>(products, HttpStatus.OK);
	}
	
	public ResponseEntity<List<Product>> fallbackAddToProduct(Exception t) {
        System.out.println("Fallback triggered: " + t.getMessage());
        return null; // empty list
    }

}
