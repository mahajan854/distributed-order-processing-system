package com.order.processing.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.data.jpa.repository.JpaRepository;

import com.order.processing.entity.Order;
import com.order.processing.enums.OrderStatus;


public interface OrderRepository extends JpaRepository<Order, Long> {


    Page<Order> findByStatus(
            OrderStatus status,
            Pageable pageable
    );


    Page<Order> findByUserId(
            Long userId,
            Pageable pageable
    );


    List<Order> findByStatusAndCreatedAtBefore(
            OrderStatus status,
            LocalDateTime time
    );


    Long countByStatus(
            OrderStatus status
    );

}