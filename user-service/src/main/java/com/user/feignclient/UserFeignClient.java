package com.user.feignclient;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import com.user.model.Product;

//this is the client for catalog service
//pass the name of the service you want to call
@FeignClient(name = "product-service")
public interface UserFeignClient {

 @GetMapping("/p/products") // Feign will call /product-service/products automatically
 List<Product> getAllProduct();
}

