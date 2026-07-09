package com.order.processing.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.order.processing.entity.Product;
import com.order.processing.service.ProductService;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;


    @PostMapping
    public Product addProduct(@RequestBody Product product) {

        return productService.addProduct(product);

    }


    @GetMapping
    public List<Product> getProducts() {

        return productService.getProducts();

    }

}