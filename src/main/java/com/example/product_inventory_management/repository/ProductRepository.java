package com.example.product_inventory_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.product_inventory_management.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {

}