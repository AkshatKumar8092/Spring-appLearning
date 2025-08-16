package com.akshat.simpleWebApp.service;

import com.akshat.simpleWebApp.model.Product;
import com.akshat.simpleWebApp.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


@Service
public class ProductService {

    @Autowired
    ProductRepo productRepo;


    public List<Product> getProducts(){
        return productRepo.findAll();
    }

    public Product getProductsById(int id){
        return productRepo.findByProductId(id).orElse(new Product());
    }

    public void addProduct(Product product) {
        productRepo.save(product);
        System.out.println("Product added: " + product.getProductName());
    }


    public void updateProduct(Product product) {
        productRepo.save(product);
    }
    public void deleteProduct(int product) {
        productRepo.deleteById(product);
    }
}
