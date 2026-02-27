package com.sentinel.ssp.repository;

import com.sentinel.ssp.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {



}
