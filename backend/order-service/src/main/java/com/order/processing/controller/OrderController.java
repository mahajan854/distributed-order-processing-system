package com.order.processing.controller;

import com.order.processing.dto.OrderDetailsResponse;
import com.order.processing.dto.OrderRequest;
import com.order.processing.dto.OrderResponse;
import com.order.processing.entity.Order;
import com.order.processing.service.OrderService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;

import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;


    @PostMapping
    public OrderResponse createOrder(@Valid @RequestBody OrderRequest request) {

        return orderService.createOrder(request);

    }


    @GetMapping
    public Page<Order> getOrders(@RequestParam(defaultValue = "0") int page,
                                 @RequestParam(defaultValue = "10") int size) {

        return orderService.getOrders(page,size);

    }


    @GetMapping("/{id}")
    public OrderDetailsResponse getOrderById(@PathVariable Long id) {

        return orderService.getOrderById(id);

    }


    @PostMapping("/{id}/cancel")
    public OrderResponse cancelOrder(@PathVariable Long id) {

        return orderService.cancelOrder(id);

    }

}