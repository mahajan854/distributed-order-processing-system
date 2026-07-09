package com.order.processing.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.order.processing.entity.Payment;


public interface PaymentRepository extends JpaRepository<Payment, Long> {

    boolean existsByTransactionId(String transactionId);

    Optional<Payment> findByTransactionId(String transactionId);

}