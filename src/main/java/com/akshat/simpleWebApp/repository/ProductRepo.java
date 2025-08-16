package com.akshat.simpleWebApp.repository;


import com.akshat.simpleWebApp.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductRepo extends JpaRepository<Product, Integer> {


    Optional<Product> findByProductId(int productId);
}
