package com.user.service;

import java.util.List;

import com.user.model.Product;

public interface UserFeignClientService {

	List<Product> getAllProducts();

}
