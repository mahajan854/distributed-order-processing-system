package com.order.processing.repository;


import com.order.processing.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PaymentRepository extends JpaRepository<Payment, Long> {
     boolean existsByTransactionId(
            String transactionId
    );

}