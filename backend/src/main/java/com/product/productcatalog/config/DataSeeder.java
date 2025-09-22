package com.product.productcatalog.config;

import java.util.Arrays;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.product.productcatalog.Repository.CategoryRepository;
import com.product.productcatalog.Repository.ProductRepository;
import com.product.productcatalog.model.Category;
import com.product.productcatalog.model.Product;

@Component
public class DataSeeder implements CommandLineRunner {
	
	private final ProductRepository productRepository;
	private final CategoryRepository categoryRepository;
	
	
	public DataSeeder(ProductRepository productRepository, CategoryRepository categoryRepository) {
		super();
		this.productRepository = productRepository;
		this.categoryRepository = categoryRepository;
	}


	@Override
	public void run(String...args) throws Exception{
		//Clearing all the existing data
		productRepository.deleteAll();
		categoryRepository.deleteAll();
		
		//Create Categories
		
		Category electronics=new Category();
		electronics.setName("Electronics");
		
		Category clothing=new Category();
		clothing.setName("Clothing");
		
		Category home=new Category();
		home.setName("Home and Kitchen");
		
		categoryRepository.saveAll(Arrays.asList(electronics,home,clothing));
		
		Product phone=new Product();
		phone.setName("Samsung Smartphone");
		phone.setDescription("Latest smartphone");
		phone.setImageUrl("https://placehold.co/600x400");
		phone.setPrice(699);
		phone.setCategory(electronics);
		
		Product hoody=new Product();
		hoody.setName("Winter Hoody");
		hoody.setDescription("Cozy and sytlish");
		hoody.setImageUrl("https://placehold.co/600x400");
		hoody.setPrice(299);
		hoody.setCategory(clothing);
		
		Product mixer=new Product();
		mixer.setName("Mixer");
		mixer.setDescription("Highly Efficient and High power");
		mixer.setImageUrl("https://placehold.co/600x400");
		mixer.setPrice(699);
		mixer.setCategory(home);
		
		Product Laptop =new Product();
		Laptop.setName("Dell Inspiron");
		Laptop.setDescription("High performance CPU");
		Laptop.setImageUrl("https://placehold.co/600x400");
		Laptop.setPrice(1000);
		Laptop.setCategory(electronics);
		
		Product speaker=new Product();
		speaker.setName("Bluetooth Speaker");
		speaker.setDescription("Dolby atmos high quality audio");
		speaker.setImageUrl("https://placehold.co/600x400");
		speaker.setPrice(499);
		speaker.setCategory(electronics);
		
		Product tshirt=new Product();
		tshirt.setName("T-Shirt");
		tshirt.setDescription("Stylist fit");
		tshirt.setImageUrl("https://placehold.co/600x400");
		tshirt.setPrice(199);
		tshirt.setCategory(clothing);
		
		Product oven =new Product();
		oven.setName("Microwave Oven");
		oven.setDescription("High Efficient");
		oven.setImageUrl("https://placehold.co/600x400");
		oven.setPrice(899);
		oven.setCategory(home);
		
		productRepository.saveAll(Arrays.asList(phone,hoody,mixer,Laptop,speaker,tshirt,oven));
	}
}
