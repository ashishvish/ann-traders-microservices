package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.GenericResponse;
import com.example.demo.model.Order;
import com.example.demo.model.Product;
import com.example.demo.service.AWSservice;
import com.example.demo.service.ApplicationService;

@RestController
public class ApplicationController {
	
	@Autowired
	private ApplicationService service;
	@Autowired
	private AWSservice awsService;
	

	@GetMapping(value = "/product/get")
	public List<Product> getAllProducts() {
		return service.getAllProducts();
	}

	@GetMapping(value = "/product/get/{sku}")
	public Product getProductDetails(@PathVariable String sku) {
		return service.getProduct(sku);
	}
	
	@PostMapping(value = "/product/create")
	public GenericResponse createProduct(@RequestBody Product data) {
		try {
			String fileName= awsService.putImageIntoBucket(data.getSku(), data.getProductimage());
			data.setProductimage(fileName);
			service.saveProductData(data);
		}catch(Exception e) {
			return new GenericResponse("Failure","Product creation failed");
		}
		return new GenericResponse("Success","Product created");
	}
	
	@GetMapping(value = "/order/get")
	public List<Order> getAllOrders() {
		return service.getAllOrders();
	}

	@GetMapping(value = "/order/get/{orderId}")
	public Order getOrderDetails(@PathVariable String orderId) {
		return service.getOrder(orderId);
	}
	
	@PostMapping(value = "/order/create")
	public GenericResponse orderProduct(@RequestBody Order data) {
		try {
			service.saveOrderData(data);
		}catch(Exception e) {
			return new GenericResponse("Failure","Order creation failed");
		}
		return new GenericResponse("Success","Order created");
	}
}
