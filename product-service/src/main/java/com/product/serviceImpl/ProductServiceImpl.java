package com.product.serviceImpl;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.product.model.Product;
import com.product.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {

	@Override
	public List<Product> getAllProducts() {
		 return showProduct();
	}

	private List<Product> showProduct() {
		return Arrays.asList(
                new Product(1, "Vivo Book", "Asus", "Laptops", 2000),
                new Product(2, "Ideapad S340", "Lenovo", "Laptops", 32000),
                new Product(3, "Galaxy M01", "Samsung", "Mobiles", 2000),
                new Product(4, "K6 Note", "Lenovo", "Mobiles", 22000),
                new Product(5, "HD Smart TV", "Samsung", "TV", 32000),
                new Product(6, "Thinkpad t430", "Lenovo", "Laptops", 29000),
                new Product(7, "Ultra HD Smart", "Sony TV", "TV", 42000),
                new Product(8, "Dell Inspiron", "Dell", "Laptops", 62000)
        );
	}

	

}
