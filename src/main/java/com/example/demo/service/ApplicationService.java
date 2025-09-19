package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Order;
import com.example.demo.model.Product;

@Service
public class ApplicationService {
	
	private ProductDataRepository repository;
	private OrderDataRepository orderRepository;
	
	
	public ApplicationService(ProductDataRepository repository, OrderDataRepository orderRepository) {
		this.repository = repository;
		this.orderRepository= orderRepository;
	}

	public List<Product> getAllProducts() {
		return repository.findAll();
	}

	public void saveProductData(Product data) {
		repository.save(data);
	}

	public Product getProduct(String sku) {
		return repository.findProductBySku(sku);
	}

	public void saveOrderData(Order data) {
		orderRepository.save(data);
		
	}

	public List<Order> getAllOrders() {
		return orderRepository.findAll();
	}

	public Order getOrder(String orderId) {
		return orderRepository.findOrderByOrderId(orderId);
	}

}
