package com.example.Lab4.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Lab4.model.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {

}
