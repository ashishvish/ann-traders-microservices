
package com.example.demo.service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.model.Product;

public interface ProductDataRepository extends JpaRepository<Product, String> {
	@Query(value = "SELECT * FROM product WHERE sku = ?1", nativeQuery = true)
	Product findProductBySku(String sku);

}