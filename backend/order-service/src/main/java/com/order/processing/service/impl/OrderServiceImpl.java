package com.order.processing.service.impl;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.order.processing.dto.OrderDetailsResponse;
import com.order.processing.dto.OrderRequest;
import com.order.processing.dto.OrderResponse;

import com.order.processing.entity.Order;
import com.order.processing.entity.OrderHistory;
import com.order.processing.entity.Product;

import com.order.processing.enums.OrderStatus;

import com.order.processing.repository.OrderHistoryRepository;
import com.order.processing.repository.OrderRepository;
import com.order.processing.repository.ProductRepository;

import com.order.processing.service.OrderService;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final ProductRepository productRepository;

    private final OrderRepository orderRepository;

    private final OrderHistoryRepository orderHistoryRepository;


    @Override
    @Transactional
    public OrderResponse createOrder(OrderRequest request) {

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));


        if(product.getStock() < request.getQuantity()) {

            return new OrderResponse(null,"FAILED","Product out of stock");

        }


        product.setStock(product.getStock() - request.getQuantity());


        BigDecimal totalAmount = product.getPrice()
                .multiply(BigDecimal.valueOf(request.getQuantity()));


        Order order = new Order();

        order.setUserId(request.getUserId());

        order.setProductId(product.getId());

        order.setQuantity(request.getQuantity());

        order.setTotalAmount(totalAmount);

        order.setStatus(OrderStatus.PAYMENT_PENDING);

        order.setCreatedAt(LocalDateTime.now());


        orderRepository.save(order);



        OrderHistory history = new OrderHistory();

        history.setOrderId(order.getId());

        history.setPreviousStatus("CREATED");

        history.setCurrentStatus(order.getStatus().name());

        history.setCreatedAt(LocalDateTime.now());


        orderHistoryRepository.save(history);



        return new OrderResponse(
                order.getId(),
                order.getStatus().name(),
                "Order placed successfully"
        );

    }



    @Override
    public Page<Order> getOrders(int page, int size) {

        return orderRepository.findAll(
                PageRequest.of(page,size)
        );

    }



    @Override
    public OrderDetailsResponse getOrderById(Long id) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));


        return new OrderDetailsResponse(
                order,
                orderHistoryRepository.findByOrderId(id)
        );

    }



    @Override
    @Transactional
    public OrderResponse cancelOrder(Long id) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));


        String oldStatus = order.getStatus().name();


        order.setStatus(OrderStatus.CANCELLED);


        orderRepository.save(order);



        OrderHistory history = new OrderHistory();

        history.setOrderId(order.getId());

        history.setPreviousStatus(oldStatus);

        history.setCurrentStatus(OrderStatus.CANCELLED.name());

        history.setCreatedAt(LocalDateTime.now());


        orderHistoryRepository.save(history);



        return new OrderResponse(
                order.getId(),
                order.getStatus().name(),
                "Order cancelled successfully"
        );

    }

}