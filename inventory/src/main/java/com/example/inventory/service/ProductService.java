package com.example.inventory.service;

import java.util.List;

import com.example.inventory.entity.Product;

public interface ProductService {

    Product addProduct(Product product);

    List<Product> getAllProducts();

    Product getProductById(Integer id);

    Product updateProduct(Integer id, Product product);

    void deleteProduct(Integer id);

    List<Product> getProductsByCategory(String category);

    List<Product> getProductsByPrice(double price);

    List<Product> getProductsByStock(int quantity);

}