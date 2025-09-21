package com.user.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.user.feignclient.UserFeignClient;
import com.user.model.Product;
import com.user.service.UserFeignClientService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class UserFeignClientServiceImpl implements UserFeignClientService{
	
	 @Autowired
	 private UserFeignClient userFeignClient;

	@Override
	public List<Product> getAllProducts() {
		return userFeignClient.getAllProduct();
	}
	
	
	 

}
