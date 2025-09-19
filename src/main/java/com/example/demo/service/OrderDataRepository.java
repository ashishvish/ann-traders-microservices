
package com.example.demo.service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.model.Order;

public interface OrderDataRepository extends JpaRepository<Order, String> {

	@Query(value = "SELECT * FROM order WHERE orderId = ?1", nativeQuery = true)
	Order findOrderByOrderId(String orderId);
}