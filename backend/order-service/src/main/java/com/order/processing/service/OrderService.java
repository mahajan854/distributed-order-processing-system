package com.order.processing.service;

import com.order.processing.dto.OrderDetailsResponse;
import com.order.processing.dto.OrderRequest;
import com.order.processing.dto.OrderResponse;
import com.order.processing.entity.Order;

import org.springframework.data.domain.Page;


public interface OrderService {


    OrderResponse createOrder(OrderRequest request);


    Page<Order> getOrders(int page, int size);


    OrderDetailsResponse getOrderById(Long id);


    OrderResponse cancelOrder(Long id);

}