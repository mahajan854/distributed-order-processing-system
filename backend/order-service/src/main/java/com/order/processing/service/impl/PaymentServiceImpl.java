package com.order.processing.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.order.processing.dto.PaymentRequest;
import com.order.processing.dto.PaymentResponse;

import com.order.processing.entity.Order;
import com.order.processing.entity.Payment;
import com.order.processing.entity.Product;

import com.order.processing.enums.OrderStatus;
import com.order.processing.enums.PaymentStatus;

import com.order.processing.exception.ResourceNotFoundException;

import com.order.processing.repository.OrderRepository;
import com.order.processing.repository.PaymentRepository;
import com.order.processing.repository.ProductRepository;

import com.order.processing.service.PaymentService;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;

    private final OrderRepository orderRepository;

    private final ProductRepository productRepository;


    @Override
    @Transactional
    public PaymentResponse processPayment(PaymentRequest request) {

        return paymentWebhook(request);

    }



    @Override
    @Transactional
    public PaymentResponse paymentWebhook(PaymentRequest request) {


        if(paymentRepository.existsByTransactionId(request.getTransactionId())) {

            return new PaymentResponse(
                    request.getOrderId(),
                    "DUPLICATE",
                    "Payment already processed"
            );

        }


        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found")
                );


        Payment payment = new Payment();

        payment.setOrderId(order.getId());

        payment.setTransactionId(request.getTransactionId());


        boolean success = Math.random() > 0.3;


        if(success) {

            payment.setStatus(PaymentStatus.SUCCESS);

            order.setStatus(OrderStatus.CONFIRMED);

        } 
        else {

            payment.setStatus(PaymentStatus.FAILED);

            order.setStatus(OrderStatus.FAILED);


            Product product = productRepository.findById(order.getProductId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException("Product not found")
                    );


            product.setStock(
                    product.getStock() + order.getQuantity()
            );


            productRepository.save(product);

        }


        paymentRepository.save(payment);

        orderRepository.save(order);



        return new PaymentResponse(
                order.getId(),
                payment.getStatus().name(),
                "Payment processed successfully"
        );

    }

}