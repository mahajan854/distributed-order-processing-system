package com.order.processing.service;

import java.util.List;

import com.order.processing.entity.Product;


public interface ProductService {

    Product addProduct(Product product);

    List<Product> getProducts();

}