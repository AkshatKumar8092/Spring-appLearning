package com.akshat.simpleWebApp.controller;


import com.akshat.simpleWebApp.model.Product;
import com.akshat.simpleWebApp.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    @Autowired
    ProductService service;


    @GetMapping("/products")
    public List<Product> getProduct() {
        return service.getProducts();
    }

    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable int id) {
        return service.getProductsById(id);
    }


    @PostMapping("/products/add")
    public String addProduct(@RequestBody Product product) {
        service.addProduct(product);
        System.out.println(product);
        return "Product added successfully: " + product.getProductName();
    }

    @PutMapping("/products/update")
    public void updateProduct(@RequestBody Product product) {
        service.updateProduct(product);
        System.out.println("Product updated: " + product.getProductName());
    }

    @DeleteMapping("/products/delete/{id}")
    public void deleteProduct(@PathVariable int id) {
        service.deleteProduct(id);
    }
}
