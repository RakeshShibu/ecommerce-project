package com.product.productcatalog.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.product.productcatalog.Repository.ProductRepository;
import com.product.productcatalog.model.Product;

@Service
public class ProductService {
	private final ProductRepository productRepository;

	public ProductService(ProductRepository productRepository) {
		super();
		this.productRepository = productRepository;
	}
	
	public List<Product> getAllProducts(){
		return productRepository.findAll();
	}
	
	public List<Product> getProductByCategory(Long CategoryId){
		return productRepository.findByCategoryId(CategoryId);
	}
}	
