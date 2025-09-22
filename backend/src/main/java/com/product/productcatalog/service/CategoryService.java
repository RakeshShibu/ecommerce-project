package com.product.productcatalog.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import com.product.productcatalog.Repository.CategoryRepository;
import com.product.productcatalog.model.Category;

@Service
public class CategoryService {
	private CategoryRepository categoryRepository;

	public CategoryService(CategoryRepository categoryRepository) {
		super();
		this.categoryRepository = categoryRepository;
	}
	
	@GetMapping
	public List<Category> getAllCategories() {
		return categoryRepository.findAll();
	}
}
