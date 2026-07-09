package com.order.processing.repository;


import com.order.processing.entity.OrderHistory;
import org.springframework.data.jpa.repository.JpaRepository;


public interface OrderHistoryRepository extends JpaRepository<OrderHistory, Long> {


}