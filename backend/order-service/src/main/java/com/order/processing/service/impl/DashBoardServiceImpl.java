package com.order.processing.service.impl;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import com.order.processing.dto.DashboardResponse;

import com.order.processing.enums.OrderStatus;

import com.order.processing.repository.OrderRepository;

import com.order.processing.service.DashboardService;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class DashBoardServiceImpl implements DashboardService {

    private final OrderRepository orderRepository;


    @Override
    public DashboardResponse getDashboard() {


        Long totalOrders =
                orderRepository.count();


        Long pending =
                orderRepository.countByStatus(
                        OrderStatus.PAYMENT_PENDING
                );


        Long confirmed =
                orderRepository.countByStatus(
                        OrderStatus.CONFIRMED
                );


        Long failed =
                orderRepository.countByStatus(
                        OrderStatus.FAILED
                );


        BigDecimal revenue =
                orderRepository.findAll()
                        .stream()
                        .filter(order ->
                                order.getStatus()
                                == OrderStatus.CONFIRMED
                        )
                        .map(order ->
                                order.getTotalAmount()
                        )
                        .reduce(
                                BigDecimal.ZERO,
                                BigDecimal::add
                        );


        return new DashboardResponse(
                totalOrders,
                pending,
                confirmed,
                failed,
                revenue
        );

    }

}