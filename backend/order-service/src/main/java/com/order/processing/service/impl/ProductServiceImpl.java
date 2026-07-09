package com.order.processing.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.order.processing.entity.Product;
import com.order.processing.repository.ProductRepository;
import com.order.processing.service.ProductService;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;


    @Override
    public Product addProduct(Product product) {

        return productRepository.save(product);

    }


    @Override
    public List<Product> getProducts() {

        return productRepository.findAll();

    }

}