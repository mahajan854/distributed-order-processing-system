package com.order.processing.service.impl;

import java.util.Random;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.order.processing.dto.PaymentRequest;
import com.order.processing.dto.PaymentResponse;

import com.order.processing.entity.Order;
import com.order.processing.entity.Payment;

import com.order.processing.enums.OrderStatus;
import com.order.processing.enums.PaymentStatus;

import com.order.processing.repository.OrderRepository;
import com.order.processing.repository.PaymentRepository;

import com.order.processing.service.PaymentService;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;

    private final OrderRepository orderRepository;


    @Override
    @Transactional
    public PaymentResponse processPayment(PaymentRequest request) {


        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found"));


        boolean success = new Random().nextInt(100) < 70;


        Payment payment = new Payment();

        payment.setOrderId(order.getId());

        payment.setTransactionId(request.getTransactionId());


        if(success) {

            payment.setStatus(PaymentStatus.SUCCESS);

            order.setStatus(OrderStatus.CONFIRMED);

        }
        else {

            payment.setStatus(PaymentStatus.FAILED);

            order.setStatus(OrderStatus.FAILED);

        }


        paymentRepository.save(payment);

        orderRepository.save(order);


        return new PaymentResponse(
                order.getId(),
                payment.getStatus().name(),
                "Payment processed"
        );

    }

}