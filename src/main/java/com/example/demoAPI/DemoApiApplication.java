package com.example.demoAPI;

import com.example.demoAPI.cache.PropertyCacheImpl;
import com.example.demoAPI.repository.PropertyRepoImpl;
import com.example.demoAPI.resolver.PropertyResolver;
import com.example.demoAPI.service.JavaPropertyService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.HashSet;
import java.util.Set;

@SpringBootApplication
public class DemoApiApplication {

	/**
	 *
	 Design and implement a backend API to fetch a real estate listing by ID.
	 This endpoint is read-heavy and must be fast.
	 */
	public static void main(String[] args) throws InterruptedException {
		SpringApplication.run(DemoApiApplication.class, args);

		// Without graphQL layer

		JavaPropertyService javaPropertyService= new JavaPropertyService(new PropertyCacheImpl(), new PropertyRepoImpl());
//		System.out.println(javaPropertyService.getPropertyDto(1));
//
//		Thread.sleep(5000);
//		System.out.println(javaPropertyService.getPropertyDto(1));
//		Thread.sleep(100);
//		System.out.println(javaPropertyService.getPropertyDto(1));
//		System.out.println(javaPropertyService.getPropertyDto(1));

		// With graphQL Layer
		PropertyResolver propertyResolver= new PropertyResolver(javaPropertyService);

		Set<String> set1= Set.of("id", "age", "location");
		System.out.println(propertyResolver.resolveProperty(set1,1));

		Thread.sleep(5000);
		Set<String> set2= Set.of("location","doesntExist");
		System.out.println(propertyResolver.resolveProperty(set2,1));

		Thread.sleep(100);
		Set<String> set3= Set.of("age","squareFeet");
		System.out.println(propertyResolver.resolveProperty(set3,1));
		System.out.println(propertyResolver.resolveProperty(set3,1));



	}

}
