package com.order.processing.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.order.processing.entity.OrderHistory;


public interface OrderHistoryRepository extends JpaRepository<OrderHistory, Long> {

    List<OrderHistory> findByOrderId(Long orderId);
}